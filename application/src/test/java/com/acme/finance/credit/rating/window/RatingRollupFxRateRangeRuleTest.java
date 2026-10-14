package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRollupFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RatingRollupFxRateRangeRule rule = new RatingRollupFxRateRangeRule(8.3, 132.1);
        RatingRollup item = RatingRollups.newRatingRollup("x", "y");
        item.setFxRate(133.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
