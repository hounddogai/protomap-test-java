package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateAdjustmentRequiredNameRule rule = new TemplateAdjustmentRequiredNameRule("template adjustment needs a value");
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
