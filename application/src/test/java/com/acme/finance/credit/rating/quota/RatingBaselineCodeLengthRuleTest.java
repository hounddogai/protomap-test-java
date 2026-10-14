package com.acme.finance.credit.rating.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingBaselineCodeLengthRule rule = new RatingBaselineCodeLengthRule(16);
        RatingBaseline item = RatingBaselines.newRatingBaseline("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
