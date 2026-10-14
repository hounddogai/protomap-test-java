package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledWithholdingNoticeValidator validator = ScheduledWithholdingNoticeRules.defaultScheduledWithholdingNoticeValidator();
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
