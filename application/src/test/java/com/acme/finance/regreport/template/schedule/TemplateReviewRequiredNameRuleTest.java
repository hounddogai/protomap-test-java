package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateReviewRequiredNameRule rule = new TemplateReviewRequiredNameRule("template review needs a value");
        TemplateReview item = TemplateReviews.newTemplateReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
