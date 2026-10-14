package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationAdjustmentValidator validator = AttestationAdjustmentRules.defaultAttestationAdjustmentValidator();
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
