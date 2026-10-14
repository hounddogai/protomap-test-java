package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingExceptionPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RatingExceptionPrincipalRangeRule rule = new RatingExceptionPrincipalRangeRule(9.3, 2478.7);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setPrincipal(2480.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
