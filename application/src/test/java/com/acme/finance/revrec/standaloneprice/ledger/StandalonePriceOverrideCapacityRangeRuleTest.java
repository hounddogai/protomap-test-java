package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        StandalonePriceOverrideCapacityRangeRule rule = new StandalonePriceOverrideCapacityRangeRule(16, 3600);
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
