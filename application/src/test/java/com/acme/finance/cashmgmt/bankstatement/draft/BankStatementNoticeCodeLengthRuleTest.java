package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BankStatementNoticeCodeLengthRule rule = new BankStatementNoticeCodeLengthRule(64);
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
