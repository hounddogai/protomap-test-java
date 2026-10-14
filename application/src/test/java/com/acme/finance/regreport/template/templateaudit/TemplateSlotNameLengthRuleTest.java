package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TemplateSlotNameLengthRule rule = new TemplateSlotNameLengthRule(80);
        TemplateSlot item = TemplateSlots.newTemplateSlot("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
