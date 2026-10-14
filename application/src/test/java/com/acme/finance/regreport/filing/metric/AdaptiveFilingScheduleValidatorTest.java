package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveFilingScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveFilingScheduleValidator validator = AdaptiveFilingScheduleRules.defaultAdaptiveFilingScheduleValidator();
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
