package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAgreementBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AccrualAgreementBudgetRangeRule rule = new AccrualAgreementBudgetRangeRule(8.6, 1541.2);
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("x", "y");
        item.setBudget(1542.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
