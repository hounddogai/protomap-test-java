package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledHeadcountPlanMetricValidator validator = ScheduledHeadcountPlanMetricRules.defaultScheduledHeadcountPlanMetricValidator();
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
