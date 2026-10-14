package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackWithholdingSlotRequiredCodeRule rule = new FallbackWithholdingSlotRequiredCodeRule("fallback withholding slot needs an entry");
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
