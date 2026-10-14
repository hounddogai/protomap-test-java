package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RatingSegmentNameLengthRule rule = new RatingSegmentNameLengthRule(80);
        RatingSegment item = RatingSegments.newRatingSegment("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
