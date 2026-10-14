package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateItemRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateItemRequiredCodeRule rule = new TemplateItemRequiredCodeRule("template item needs this field");
        TemplateItem item = TemplateItems.newTemplateItem("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
