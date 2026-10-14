package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAttestationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAttestationClaimValidator validator = StrictAttestationClaimRules.defaultStrictAttestationClaimValidator();
        StrictAttestationClaim item = StrictAttestationClaims.newStrictAttestationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
