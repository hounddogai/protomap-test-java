package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BankStatementRequestRequiredCodeRule rule = new BankStatementRequestRequiredCodeRule("bank statement request needs this field");
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
