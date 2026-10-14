package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackWithholdingSlotRequiredTitleRule rule = new FallbackWithholdingSlotRequiredTitleRule("fallback withholding slot needs a value");
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
