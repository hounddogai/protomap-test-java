package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        AdaptiveTemplateSlotAttemptsRangeRule rule = new AdaptiveTemplateSlotAttemptsRangeRule(64, 120);
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("x", "y");
        item.setAttempts(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
