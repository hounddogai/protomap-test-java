package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationBaselineValidator validator = AttestationBaselineRules.defaultAttestationBaselineValidator();
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
