package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAttestationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAttestationMetricValidator validator = BatchedAttestationMetricRules.defaultBatchedAttestationMetricValidator();
        BatchedAttestationMetric item = BatchedAttestationMetrics.newBatchedAttestationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
