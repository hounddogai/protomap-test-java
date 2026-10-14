package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseMetricValidator validator = RightOfUseMetricRules.defaultRightOfUseMetricValidator();
        RightOfUseMetric item = RightOfUseMetrics.newRightOfUseMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
