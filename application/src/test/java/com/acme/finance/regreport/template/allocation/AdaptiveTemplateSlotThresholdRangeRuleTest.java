package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AdaptiveTemplateSlotThresholdRangeRule rule = new AdaptiveTemplateSlotThresholdRangeRule(2.5, 4393.7);
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("x", "y");
        item.setThreshold(4395.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
