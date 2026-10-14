package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CappedPolicyBreachAdjustmentAmountRangeRule rule = new CappedPolicyBreachAdjustmentAmountRangeRule(8.5, 1432.8);
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("x", "y");
        item.setAmount(1434.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
