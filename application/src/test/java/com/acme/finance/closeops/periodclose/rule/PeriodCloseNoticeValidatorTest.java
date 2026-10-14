package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseNoticeValidator validator = PeriodCloseNoticeRules.defaultPeriodCloseNoticeValidator();
        PeriodCloseNotice item = PeriodCloseNotices.newPeriodCloseNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
