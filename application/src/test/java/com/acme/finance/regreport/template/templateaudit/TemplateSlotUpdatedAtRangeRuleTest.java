package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSlotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        TemplateSlotUpdatedAtRangeRule rule = new TemplateSlotUpdatedAtRangeRule(32, 3600);
        TemplateSlot item = TemplateSlots.newTemplateSlot("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
