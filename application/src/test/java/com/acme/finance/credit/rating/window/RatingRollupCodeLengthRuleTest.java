package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingRollupCodeLengthRule rule = new RatingRollupCodeLengthRule(1000);
        RatingRollup item = RatingRollups.newRatingRollup("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
