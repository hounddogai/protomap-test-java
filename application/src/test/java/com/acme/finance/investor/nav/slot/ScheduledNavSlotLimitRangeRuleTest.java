package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledNavSlotLimitRangeRule rule = new ScheduledNavSlotLimitRangeRule(120, 3600);
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
