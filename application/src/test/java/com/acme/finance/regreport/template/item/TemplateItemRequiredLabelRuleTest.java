package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateItemRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TemplateItemRequiredLabelRule rule = new TemplateItemRequiredLabelRule("template item needs a value");
        TemplateItem item = TemplateItems.newTemplateItem("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
