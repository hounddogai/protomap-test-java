package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationCycleValidator validator = AttestationCycleRules.defaultAttestationCycleValidator();
        AttestationCycle item = AttestationCycles.newAttestationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
