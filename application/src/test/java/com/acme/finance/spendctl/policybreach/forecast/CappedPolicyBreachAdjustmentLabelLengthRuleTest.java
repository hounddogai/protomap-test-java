package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedPolicyBreachAdjustmentLabelLengthRule rule = new CappedPolicyBreachAdjustmentLabelLengthRule(1000);
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
