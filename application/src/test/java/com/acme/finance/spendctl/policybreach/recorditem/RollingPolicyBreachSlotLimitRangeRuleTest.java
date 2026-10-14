package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPolicyBreachSlotLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        RollingPolicyBreachSlotLimitRangeRule rule = new RollingPolicyBreachSlotLimitRangeRule(64, 120);
        RollingPolicyBreachSlot item = RollingPolicyBreachSlots.newRollingPolicyBreachSlot("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
