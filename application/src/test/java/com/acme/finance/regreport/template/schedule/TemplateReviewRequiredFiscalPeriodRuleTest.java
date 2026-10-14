package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateReviewRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        TemplateReviewRequiredFiscalPeriodRule rule = new TemplateReviewRequiredFiscalPeriodRule("template review needs this field");
        TemplateReview item = TemplateReviews.newTemplateReview("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
