package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingThresholdCodeLengthRule rule = new RatingThresholdCodeLengthRule(64);
        RatingThreshold item = RatingThresholds.newRatingThreshold("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
