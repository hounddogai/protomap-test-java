package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BankStatementRequestCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        BankStatementRequestCounterpartyLengthRule rule = new BankStatementRequestCounterpartyLengthRule(64);
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("x", "y");
        item.setCounterparty("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
