package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BankStatementNoticeRequiredTitleRule rule = new BankStatementNoticeRequiredTitleRule("bank statement notice needs an entry");
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
