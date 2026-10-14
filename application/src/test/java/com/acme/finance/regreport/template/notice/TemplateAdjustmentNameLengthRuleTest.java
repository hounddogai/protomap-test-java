package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TemplateAdjustmentNameLengthRule rule = new TemplateAdjustmentNameLengthRule(80);
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
