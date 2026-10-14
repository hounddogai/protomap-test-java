package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMappingSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RatingMappingSummaryLengthRule rule = new RatingMappingSummaryLengthRule(86400);
        RatingMapping item = RatingMappings.newRatingMapping("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
