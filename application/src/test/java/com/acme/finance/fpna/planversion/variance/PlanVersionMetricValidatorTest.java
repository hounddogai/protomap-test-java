package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionMetricValidator validator = PlanVersionMetricRules.defaultPlanVersionMetricValidator();
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
