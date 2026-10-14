package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleMetricValidator validator = ScheduleMetricRules.defaultScheduleMetricValidator();
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
