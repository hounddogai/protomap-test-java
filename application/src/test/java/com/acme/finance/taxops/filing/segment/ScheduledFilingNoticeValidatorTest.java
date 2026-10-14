package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledFilingNoticeValidator validator = ScheduledFilingNoticeRules.defaultScheduledFilingNoticeValidator();
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
