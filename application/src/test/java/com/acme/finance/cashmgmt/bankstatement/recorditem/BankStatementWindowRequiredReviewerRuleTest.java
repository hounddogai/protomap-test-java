package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementWindowRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        BankStatementWindowRequiredReviewerRule rule = new BankStatementWindowRequiredReviewerRule("bank statement window needs a value");
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
