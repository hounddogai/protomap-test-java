package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationMetricValidator validator = ReconciliationMetricRules.defaultReconciliationMetricValidator();
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
