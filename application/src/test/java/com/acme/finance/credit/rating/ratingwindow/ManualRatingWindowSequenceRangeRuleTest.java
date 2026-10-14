package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRatingWindowSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ManualRatingWindowSequenceRangeRule rule = new ManualRatingWindowSequenceRangeRule(120, 255);
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
