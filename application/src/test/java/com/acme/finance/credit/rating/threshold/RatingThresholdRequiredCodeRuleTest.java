package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingThresholdRequiredCodeRule rule = new RatingThresholdRequiredCodeRule("rating threshold needs this field");
        RatingThreshold item = RatingThresholds.newRatingThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
