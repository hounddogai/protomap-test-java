package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StandalonePriceBaselineRequiredLabelRule rule = new StandalonePriceBaselineRequiredLabelRule("standalone price baseline needs this field");
        StandalonePriceBaseline item = StandalonePriceBaselines.newStandalonePriceBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
