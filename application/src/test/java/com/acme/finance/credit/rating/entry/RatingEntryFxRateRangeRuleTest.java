package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingEntryFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RatingEntryFxRateRangeRule rule = new RatingEntryFxRateRangeRule(0.0, 235.2);
        RatingEntry item = RatingEntries.newRatingEntry("x", "y");
        item.setFxRate(236.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
