package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        StandalonePriceOverrideMaximumRangeRule rule = new StandalonePriceOverrideMaximumRangeRule(9.0, 1239.1);
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("x", "y");
        item.setMaximum(1240.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
