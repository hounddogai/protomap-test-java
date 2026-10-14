package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMappingRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        RatingMappingRequiredSegmentRule rule = new RatingMappingRequiredSegmentRule("rating mapping needs this field");
        RatingMapping item = RatingMappings.newRatingMapping("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
