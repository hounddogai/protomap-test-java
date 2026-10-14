package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMappingSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        RatingMappingSegmentLengthRule rule = new RatingMappingSegmentLengthRule(86400);
        RatingMapping item = RatingMappings.newRatingMapping("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
