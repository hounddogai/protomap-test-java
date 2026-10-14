package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationReviewCodeLengthRule rule = new ValidationReviewCodeLengthRule(86400);
        ValidationReview item = ValidationReviews.newValidationReview("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
