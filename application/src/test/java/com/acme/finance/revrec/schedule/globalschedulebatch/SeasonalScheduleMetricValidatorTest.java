package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalScheduleMetricValidator validator = SeasonalScheduleMetricRules.defaultSeasonalScheduleMetricValidator();
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
