package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateAgreementRequiredCodeRule rule = new TemplateAgreementRequiredCodeRule("template agreement needs an entry");
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
