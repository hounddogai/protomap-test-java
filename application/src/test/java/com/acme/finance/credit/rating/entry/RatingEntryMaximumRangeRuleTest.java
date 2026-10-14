package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingEntryMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RatingEntryMaximumRangeRule rule = new RatingEntryMaximumRangeRule(8.6, 1283.7);
        RatingEntry item = RatingEntries.newRatingEntry("x", "y");
        item.setMaximum(1285.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
