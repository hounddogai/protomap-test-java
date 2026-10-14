package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TemplateRequestNameLengthRule rule = new TemplateRequestNameLengthRule(64);
        TemplateRequest item = TemplateRequests.newTemplateRequest("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
