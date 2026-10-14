package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplateExceptionTitleLengthRule rule = new TemplateExceptionTitleLengthRule(80);
        TemplateException item = TemplateExceptions.newTemplateException("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
