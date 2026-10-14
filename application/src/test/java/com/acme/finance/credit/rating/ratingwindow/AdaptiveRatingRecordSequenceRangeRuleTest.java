package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AdaptiveRatingRecordSequenceRangeRule rule = new AdaptiveRatingRecordSequenceRangeRule(120, 3600);
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
