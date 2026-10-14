package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateReviewRequiredCodeRule rule = new TemplateReviewRequiredCodeRule("template review needs an entry");
        TemplateReview item = TemplateReviews.newTemplateReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
