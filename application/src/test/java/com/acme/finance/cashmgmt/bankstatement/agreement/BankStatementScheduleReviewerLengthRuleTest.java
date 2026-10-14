package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementScheduleReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        BankStatementScheduleReviewerLengthRule rule = new BankStatementScheduleReviewerLengthRule(32);
        BankStatementSchedule item = BankStatementSchedules.newBankStatementSchedule("x", "y");
        item.setReviewer("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
