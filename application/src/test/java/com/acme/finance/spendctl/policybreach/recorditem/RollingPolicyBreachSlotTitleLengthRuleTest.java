package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingPolicyBreachSlotTitleLengthRule rule = new RollingPolicyBreachSlotTitleLengthRule(16);
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
