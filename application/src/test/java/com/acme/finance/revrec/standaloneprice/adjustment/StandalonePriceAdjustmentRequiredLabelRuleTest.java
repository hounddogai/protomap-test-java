package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StandalonePriceAdjustmentRequiredLabelRule rule = new StandalonePriceAdjustmentRequiredLabelRule("standalone price adjustment needs this field");
        StandalonePriceAdjustment item = StandalonePriceAdjustments.newStandalonePriceAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
