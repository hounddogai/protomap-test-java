package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAgreementBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PoolAgreementBudgetRangeRule rule = new PoolAgreementBudgetRangeRule(8.1, 4394.7);
        PoolAgreement item = PoolAgreements.newPoolAgreement("x", "y");
        item.setBudget(4396.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
