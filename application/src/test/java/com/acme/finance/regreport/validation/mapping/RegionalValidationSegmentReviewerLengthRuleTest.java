package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalValidationSegmentReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RegionalValidationSegmentReviewerLengthRule rule = new RegionalValidationSegmentReviewerLengthRule(64);
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("x", "y");
        item.setReviewer("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
