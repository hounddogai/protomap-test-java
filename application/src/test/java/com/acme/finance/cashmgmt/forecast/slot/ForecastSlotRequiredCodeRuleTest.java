package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastSlotRequiredCodeRule rule = new ForecastSlotRequiredCodeRule("forecast slot needs a value");
        ForecastSlot item = ForecastSlots.newForecastSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
