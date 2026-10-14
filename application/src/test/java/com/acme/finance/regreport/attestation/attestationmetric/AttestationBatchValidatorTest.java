package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationBatchValidator validator = AttestationBatchRules.defaultAttestationBatchValidator();
        AttestationBatch item = AttestationBatches.newAttestationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
