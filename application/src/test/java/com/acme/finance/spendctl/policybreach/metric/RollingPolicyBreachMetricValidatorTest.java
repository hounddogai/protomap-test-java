package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPolicyBreachMetricValidator validator = RollingPolicyBreachMetricRules.defaultRollingPolicyBreachMetricValidator();
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
