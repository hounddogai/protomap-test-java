package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateRequestInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TemplateRequestInterestRateRangeRule rule = new TemplateRequestInterestRateRangeRule(3.5, 137.0);
        TemplateRequest item = TemplateRequests.newTemplateRequest("x", "y");
        item.setInterestRate(138.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
