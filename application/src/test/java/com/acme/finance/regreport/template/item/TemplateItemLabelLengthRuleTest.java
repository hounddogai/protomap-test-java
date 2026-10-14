package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateItemLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateItemLabelLengthRule rule = new TemplateItemLabelLengthRule(80);
        TemplateItem item = TemplateItems.newTemplateItem("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
