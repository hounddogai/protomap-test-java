package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateExceptionRequiredCodeRule rule = new TemplateExceptionRequiredCodeRule("template exception needs this field");
        TemplateException item = TemplateExceptions.newTemplateException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
