package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSlotRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ForecastSlotRequiredChecksumRule rule = new ForecastSlotRequiredChecksumRule("forecast slot needs this field");
        ForecastSlot item = ForecastSlots.newForecastSlot("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
