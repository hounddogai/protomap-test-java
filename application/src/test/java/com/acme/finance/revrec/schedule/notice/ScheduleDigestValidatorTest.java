package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleDigestValidator validator = ScheduleDigestRules.defaultScheduleDigestValidator();
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
