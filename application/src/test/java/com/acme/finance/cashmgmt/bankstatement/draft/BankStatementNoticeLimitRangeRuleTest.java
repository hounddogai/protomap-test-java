package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementNoticeLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        BankStatementNoticeLimitRangeRule rule = new BankStatementNoticeLimitRangeRule(255, 86400);
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
