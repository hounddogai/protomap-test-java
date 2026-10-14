package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateAdjustmentCodeLengthRule rule = new TemplateAdjustmentCodeLengthRule(32);
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
