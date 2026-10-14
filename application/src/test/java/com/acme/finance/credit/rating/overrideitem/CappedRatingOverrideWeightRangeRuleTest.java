package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRatingOverrideWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        CappedRatingOverrideWeightRangeRule rule = new CappedRatingOverrideWeightRangeRule(7.6, 773.4);
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("x", "y");
        item.setWeight(774.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
