package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CappedLiquidityAgreementBudgetRangeRule rule = new CappedLiquidityAgreementBudgetRangeRule(6.8, 4725.0);
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("x", "y");
        item.setBudget(4726.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
