package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateReviewExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        TemplateReviewExpiresAtRangeRule rule = new TemplateReviewExpiresAtRangeRule(64, 1000);
        TemplateReview item = TemplateReviews.newTemplateReview("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
