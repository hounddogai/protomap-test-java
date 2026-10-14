package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementReviewCodeLengthRule rule = new BankStatementReviewCodeLengthRule(86400);
        BankStatementReview item = BankStatementReviews.newBankStatementReview("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
