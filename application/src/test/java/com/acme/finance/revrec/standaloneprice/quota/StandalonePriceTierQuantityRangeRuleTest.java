package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTierQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StandalonePriceTierQuantityRangeRule rule = new StandalonePriceTierQuantityRangeRule(80, 3600);
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
