package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTemplateReviewGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        PrimaryTemplateReviewGlAccountLengthRule rule = new PrimaryTemplateReviewGlAccountLengthRule(16);
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
