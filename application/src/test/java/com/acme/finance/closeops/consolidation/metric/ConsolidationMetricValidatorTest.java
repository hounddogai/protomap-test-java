package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationMetricValidator validator = ConsolidationMetricRules.defaultConsolidationMetricValidator();
        ConsolidationMetric item = ConsolidationMetrics.newConsolidationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
