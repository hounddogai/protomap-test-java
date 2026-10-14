package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSegmentOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RatingSegmentOwnerIdLengthRule rule = new RatingSegmentOwnerIdLengthRule(32);
        RatingSegment item = RatingSegments.newRatingSegment("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
