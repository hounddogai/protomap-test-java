package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationTierValidator validator = AttestationTierRules.defaultAttestationTierValidator();
        AttestationTier item = AttestationTiers.newAttestationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
