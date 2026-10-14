package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptivePoolSlotCodeLengthRule rule = new AdaptivePoolSlotCodeLengthRule(64);
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
