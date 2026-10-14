package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyLimitBreachSlotRequiredCodeRule rule = new LegacyLimitBreachSlotRequiredCodeRule("legacy limit breach slot needs this field");
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
