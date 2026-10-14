package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateSlotRequiredNameRule rule = new TemplateSlotRequiredNameRule("template slot needs an entry");
        TemplateSlot item = TemplateSlots.newTemplateSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
