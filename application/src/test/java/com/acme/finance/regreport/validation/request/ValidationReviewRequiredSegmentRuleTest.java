package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationReviewRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ValidationReviewRequiredSegmentRule rule = new ValidationReviewRequiredSegmentRule("validation review needs an entry");
        ValidationReview item = ValidationReviews.newValidationReview("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
