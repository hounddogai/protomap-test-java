package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRequestGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        BankStatementRequestGraceDaysRangeRule rule = new BankStatementRequestGraceDaysRangeRule(80, 3600);
        BankStatementRequest item = BankStatementRequests.newBankStatementRequest("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
