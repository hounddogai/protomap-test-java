package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingSegmentRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        RatingSegmentRequiredOwnerIdRule rule = new RatingSegmentRequiredOwnerIdRule("rating segment needs an entry");
        RatingSegment item = RatingSegments.newRatingSegment("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
