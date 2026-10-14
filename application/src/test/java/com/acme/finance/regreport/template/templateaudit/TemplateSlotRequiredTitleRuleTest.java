package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateSlotRequiredTitleRule rule = new TemplateSlotRequiredTitleRule("template slot needs a value");
        TemplateSlot item = TemplateSlots.newTemplateSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
