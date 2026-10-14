package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationReviewRequiredCodeRule rule = new ValidationReviewRequiredCodeRule("validation review needs an entry");
        ValidationReview item = ValidationReviews.newValidationReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
