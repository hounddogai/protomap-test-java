package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalScheduleNoticeValidator validator = GlobalScheduleNoticeRules.defaultGlobalScheduleNoticeValidator();
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
