package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StandalonePriceOverrideQuantityRangeRule rule = new StandalonePriceOverrideQuantityRangeRule(32, 255);
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
