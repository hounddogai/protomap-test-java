package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingExceptionCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        RatingExceptionCostCenterLengthRule rule = new RatingExceptionCostCenterLengthRule(86400);
        RatingException item = RatingExceptions.newRatingException("x", "y");
        item.setCostCenter("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
