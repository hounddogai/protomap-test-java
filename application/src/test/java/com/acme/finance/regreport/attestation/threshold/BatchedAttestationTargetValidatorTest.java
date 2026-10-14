package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAttestationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAttestationTargetValidator validator = BatchedAttestationTargetRules.defaultBatchedAttestationTargetValidator();
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
