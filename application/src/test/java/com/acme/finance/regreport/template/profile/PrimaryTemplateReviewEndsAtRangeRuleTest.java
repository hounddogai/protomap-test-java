package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTemplateReviewEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PrimaryTemplateReviewEndsAtRangeRule rule = new PrimaryTemplateReviewEndsAtRangeRule(64, 86400);
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
