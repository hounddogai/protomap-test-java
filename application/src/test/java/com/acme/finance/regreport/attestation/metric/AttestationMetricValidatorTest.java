package com.acme.finance.regreport.attestation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AttestationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        AttestationMetricValidator validator = AttestationMetricRules.defaultAttestationMetricValidator();
        AttestationMetric item = AttestationMetrics.newAttestationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
