package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyLimitBreachSlotSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        LegacyLimitBreachSlotSummaryLengthRule rule = new LegacyLimitBreachSlotSummaryLengthRule(86400);
        LegacyLimitBreachSlot item = LegacyLimitBreachSlots.newLegacyLimitBreachSlot("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
