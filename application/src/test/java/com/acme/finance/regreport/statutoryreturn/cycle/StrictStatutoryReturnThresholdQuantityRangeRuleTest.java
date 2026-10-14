package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnThresholdQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        StrictStatutoryReturnThresholdQuantityRangeRule rule = new StrictStatutoryReturnThresholdQuantityRangeRule(80, 255);
        StrictStatutoryReturnThreshold item = StrictStatutoryReturnThresholds.newStrictStatutoryReturnThreshold("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
