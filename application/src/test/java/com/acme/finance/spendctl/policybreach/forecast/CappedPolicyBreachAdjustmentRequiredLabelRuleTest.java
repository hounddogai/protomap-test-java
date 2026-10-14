package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedPolicyBreachAdjustmentRequiredLabelRule rule = new CappedPolicyBreachAdjustmentRequiredLabelRule("capped policy breach adjustment needs a value");
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
