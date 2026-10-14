package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePolicyRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplatePolicyRequiredNameRule rule = new TemplatePolicyRequiredNameRule("template policy needs an entry");
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
