package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalVarianceSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        RegionalVarianceSlotRateRangeRule rule = new RegionalVarianceSlotRateRangeRule(7.8, 2720.8);
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("x", "y");
        item.setRate(2722.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
