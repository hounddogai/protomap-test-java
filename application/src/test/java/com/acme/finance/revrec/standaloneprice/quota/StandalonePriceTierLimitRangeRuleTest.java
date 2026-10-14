package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTierLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        StandalonePriceTierLimitRangeRule rule = new StandalonePriceTierLimitRangeRule(255, 255);
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
