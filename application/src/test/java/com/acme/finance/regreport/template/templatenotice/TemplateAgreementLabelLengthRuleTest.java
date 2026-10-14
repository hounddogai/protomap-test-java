package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateAgreementLabelLengthRule rule = new TemplateAgreementLabelLengthRule(80);
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
