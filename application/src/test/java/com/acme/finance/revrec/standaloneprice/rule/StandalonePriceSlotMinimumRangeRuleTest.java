package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSlotMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        StandalonePriceSlotMinimumRangeRule rule = new StandalonePriceSlotMinimumRangeRule(6.9, 2120.6);
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("x", "y");
        item.setMinimum(2122.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
