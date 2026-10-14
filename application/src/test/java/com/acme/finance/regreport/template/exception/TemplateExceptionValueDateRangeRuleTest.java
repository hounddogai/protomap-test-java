package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateExceptionValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        TemplateExceptionValueDateRangeRule rule = new TemplateExceptionValueDateRangeRule(16, 120);
        TemplateException item = TemplateExceptions.newTemplateException("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
