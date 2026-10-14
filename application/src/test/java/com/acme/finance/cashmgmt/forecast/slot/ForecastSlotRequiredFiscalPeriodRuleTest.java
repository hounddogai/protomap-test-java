package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastSlotRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        ForecastSlotRequiredFiscalPeriodRule rule = new ForecastSlotRequiredFiscalPeriodRule("forecast slot needs this field");
        ForecastSlot item = ForecastSlots.newForecastSlot("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
