package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CappedPolicyBreachAdjustmentValueDateRangeRule rule = new CappedPolicyBreachAdjustmentValueDateRangeRule(1000, 86400);
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
