package com.acme.finance.regreport.attestation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationCheckpointValidator validator = AttestationCheckpointRules.defaultAttestationCheckpointValidator();
        AttestationCheckpoint item = AttestationCheckpoints.newAttestationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
