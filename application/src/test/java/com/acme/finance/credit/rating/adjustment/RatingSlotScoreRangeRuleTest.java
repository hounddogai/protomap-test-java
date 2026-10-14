package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSlotScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RatingSlotScoreRangeRule rule = new RatingSlotScoreRangeRule(5.1, 4025.6);
        RatingSlot item = RatingSlots.newRatingSlot("x", "y");
        item.setScore(4027.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
