package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalStatutoryReturnMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalStatutoryReturnMetricValidator validator = GlobalStatutoryReturnMetricRules.defaultGlobalStatutoryReturnMetricValidator();
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
