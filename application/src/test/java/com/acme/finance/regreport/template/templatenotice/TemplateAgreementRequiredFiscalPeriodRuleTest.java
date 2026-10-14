package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAgreementRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        TemplateAgreementRequiredFiscalPeriodRule rule = new TemplateAgreementRequiredFiscalPeriodRule("template agreement needs a value");
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
