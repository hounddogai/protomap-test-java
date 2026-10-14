package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        LegacyLimitBreachSlotRequiredSummaryRule rule = new LegacyLimitBreachSlotRequiredSummaryRule("legacy limit breach slot needs a value");
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
