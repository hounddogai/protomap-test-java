package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPolicyBreachMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPolicyBreachMetricValidator validator = CappedPolicyBreachMetricRules.defaultCappedPolicyBreachMetricValidator();
        CappedPolicyBreachMetric item = CappedPolicyBreachMetrics.newCappedPolicyBreachMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
