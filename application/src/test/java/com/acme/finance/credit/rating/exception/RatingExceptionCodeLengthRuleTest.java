package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingExceptionCodeLengthRule rule = new RatingExceptionCodeLengthRule(1000);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
