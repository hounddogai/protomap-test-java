package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingExceptionUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        RatingExceptionUnitLengthRule rule = new RatingExceptionUnitLengthRule(80);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
