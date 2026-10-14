package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAgreementEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        TemplateAgreementEndsAtRangeRule rule = new TemplateAgreementEndsAtRangeRule(32, 64);
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("x", "y");
        item.setEndsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
