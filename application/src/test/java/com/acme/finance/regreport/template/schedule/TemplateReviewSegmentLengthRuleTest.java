package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateReviewSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TemplateReviewSegmentLengthRule rule = new TemplateReviewSegmentLengthRule(80);
        TemplateReview item = TemplateReviews.newTemplateReview("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
