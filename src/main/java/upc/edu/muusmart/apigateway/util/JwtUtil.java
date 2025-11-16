package upc.edu.muusmart.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Utility class for validating JSON Web Tokens issued by the IAM service.
 *
 * <p>The IAM service signs tokens using a shared secret. This class
 * replicates that behaviour in the gateway to verify token integrity and
 * expiration. For security reasons, the secret should be externalised via
 * configuration (e.g. environment variables or application properties) in
 * production. For this educational project the value is hard‑coded to
 * simplify configuration.</p>
 */
@Component
public class JwtUtil {

    /**
     * NOTE: In a production environment the secret must be stored securely and
     * never committed to source control. It should be injected from
     * configuration rather than hard‑coded.
     */
    private final String jwtSecret = "ReplaceThisSecretWithAStrongKeyForProduction";

    /**
     * Signing key created from the secret. Uses HS256 for token signature.
     */
    private final SecretKey signingKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));

    /**
     * Validates the token's signature and expiration time.
     *
     * @param token the JWT string without the "Bearer " prefix
     * @return true if the token is structurally valid and has not expired
     */
    public boolean validateToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            // Parsing exceptions indicate the token is invalid (bad signature,
            // malformed or expired). Returning false prevents access.
            return false;
        }
    }
}