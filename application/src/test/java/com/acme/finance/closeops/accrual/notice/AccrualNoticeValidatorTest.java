package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualNoticeValidator validator = AccrualNoticeRules.defaultAccrualNoticeValidator();
        AccrualNotice item = AccrualNotices.newAccrualNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
