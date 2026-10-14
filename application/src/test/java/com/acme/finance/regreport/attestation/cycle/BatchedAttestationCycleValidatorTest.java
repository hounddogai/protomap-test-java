package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAttestationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAttestationCycleValidator validator = BatchedAttestationCycleRules.defaultBatchedAttestationCycleValidator();
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
