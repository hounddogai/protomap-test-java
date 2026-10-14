package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTemplateReviewRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        PrimaryTemplateReviewRatioRangeRule rule = new PrimaryTemplateReviewRatioRangeRule(0.7, 2164.4);
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("x", "y");
        item.setRatio(2165.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
