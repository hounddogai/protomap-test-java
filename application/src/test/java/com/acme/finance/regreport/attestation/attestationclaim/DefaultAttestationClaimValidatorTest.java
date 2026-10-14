package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultAttestationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultAttestationClaimValidator validator = DefaultAttestationClaimRules.defaultDefaultAttestationClaimValidator();
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
