package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRuleSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        RatingRuleSegmentLengthRule rule = new RatingRuleSegmentLengthRule(120);
        RatingRule item = RatingRules.newRatingRule("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
