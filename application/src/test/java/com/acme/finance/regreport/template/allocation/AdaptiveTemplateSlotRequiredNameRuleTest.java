package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveTemplateSlotRequiredNameRule rule = new AdaptiveTemplateSlotRequiredNameRule("adaptive template slot needs a value");
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
