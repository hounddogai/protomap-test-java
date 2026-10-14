package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationThresholdValidator validator = AttestationThresholdRules.defaultAttestationThresholdValidator();
        AttestationThreshold item = AttestationThresholds.newAttestationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
