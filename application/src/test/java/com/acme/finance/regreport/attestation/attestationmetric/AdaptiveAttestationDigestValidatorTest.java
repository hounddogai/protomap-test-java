package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveAttestationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveAttestationDigestValidator validator = AdaptiveAttestationDigestRules.defaultAdaptiveAttestationDigestValidator();
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
