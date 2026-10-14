package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateRequestRequiredCodeRule rule = new TemplateRequestRequiredCodeRule("template request needs this field");
        TemplateRequest item = TemplateRequests.newTemplateRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
