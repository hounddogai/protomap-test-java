package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateRequestCodeLengthRule rule = new TemplateRequestCodeLengthRule(120);
        TemplateRequest item = TemplateRequests.newTemplateRequest("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
