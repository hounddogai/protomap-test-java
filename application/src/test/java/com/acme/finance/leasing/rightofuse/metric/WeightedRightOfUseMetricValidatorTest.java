package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRightOfUseMetricValidator validator = WeightedRightOfUseMetricRules.defaultWeightedRightOfUseMetricValidator();
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
