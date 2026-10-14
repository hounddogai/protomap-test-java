package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateSlotCodeLengthRule rule = new TemplateSlotCodeLengthRule(64);
        TemplateSlot item = TemplateSlots.newTemplateSlot("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
