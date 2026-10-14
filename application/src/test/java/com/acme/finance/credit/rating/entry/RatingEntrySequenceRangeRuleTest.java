package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingEntrySequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        RatingEntrySequenceRangeRule rule = new RatingEntrySequenceRangeRule(64, 255);
        RatingEntry item = RatingEntries.newRatingEntry("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
