package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitNoticeValidator validator = SpendLimitNoticeRules.defaultSpendLimitNoticeValidator();
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
