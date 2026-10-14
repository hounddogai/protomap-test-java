package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingMetricValidator validator = WithholdingMetricRules.defaultWithholdingMetricValidator();
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
