package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementQuotaBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        BankStatementQuotaBudgetRangeRule rule = new BankStatementQuotaBudgetRangeRule(4.6, 1360.7);
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("x", "y");
        item.setBudget(1362.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
