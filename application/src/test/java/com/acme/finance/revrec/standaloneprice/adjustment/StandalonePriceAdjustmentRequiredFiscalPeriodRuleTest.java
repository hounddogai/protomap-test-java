package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        StandalonePriceAdjustmentRequiredFiscalPeriodRule rule = new StandalonePriceAdjustmentRequiredFiscalPeriodRule("standalone price adjustment needs this field");
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
