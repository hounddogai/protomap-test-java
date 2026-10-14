package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePoolSlotFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AdaptivePoolSlotFiscalPeriodLengthRule rule = new AdaptivePoolSlotFiscalPeriodLengthRule(1000);
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("x", "y");
        item.setFiscalPeriod("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
