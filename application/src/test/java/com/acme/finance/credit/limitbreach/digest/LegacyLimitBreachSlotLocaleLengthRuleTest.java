package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        LegacyLimitBreachSlotLocaleLengthRule rule = new LegacyLimitBreachSlotLocaleLengthRule(86400);
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("x", "y");
        item.setLocale("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
