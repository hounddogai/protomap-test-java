package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateExceptionRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateExceptionRequiredTitleRule rule = new TemplateExceptionRequiredTitleRule("template exception needs this field");
        TemplateException item = TemplateExceptions.newTemplateException("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
