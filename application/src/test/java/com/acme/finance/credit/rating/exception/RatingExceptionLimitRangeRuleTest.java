package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingExceptionLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        RatingExceptionLimitRangeRule rule = new RatingExceptionLimitRangeRule(16, 3600);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
