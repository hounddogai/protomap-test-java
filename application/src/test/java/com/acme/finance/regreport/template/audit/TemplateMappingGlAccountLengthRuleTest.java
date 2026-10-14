package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateMappingGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        TemplateMappingGlAccountLengthRule rule = new TemplateMappingGlAccountLengthRule(32);
        TemplateMapping item = TemplateMappings.newTemplateMapping("x", "y");
        item.setGlAccount("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
