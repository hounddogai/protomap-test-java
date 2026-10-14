package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingExceptionGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RatingExceptionGraceDaysRangeRule rule = new RatingExceptionGraceDaysRangeRule(32, 3600);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
