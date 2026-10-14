package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingPolicyBreachSlotCodeLengthRule rule = new RollingPolicyBreachSlotCodeLengthRule(16);
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
