package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementNoticeRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        BankStatementNoticeRegionLengthRule rule = new BankStatementNoticeRegionLengthRule(255);
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("x", "y");
        item.setRegion("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
