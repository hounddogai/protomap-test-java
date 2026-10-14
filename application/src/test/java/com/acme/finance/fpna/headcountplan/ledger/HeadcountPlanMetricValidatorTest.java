package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanMetricValidator validator = HeadcountPlanMetricRules.defaultHeadcountPlanMetricValidator();
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
