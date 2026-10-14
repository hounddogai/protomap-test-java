package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedPolicyBreachAdjustmentRequiredCodeRule rule = new CappedPolicyBreachAdjustmentRequiredCodeRule("capped policy breach adjustment needs an entry");
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
