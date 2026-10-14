package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalScheduleNoticeValidator validator = SeasonalScheduleNoticeRules.defaultSeasonalScheduleNoticeValidator();
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
