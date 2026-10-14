package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplatePolicyRequiredCodeRule rule = new TemplatePolicyRequiredCodeRule("template policy needs this field");
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
