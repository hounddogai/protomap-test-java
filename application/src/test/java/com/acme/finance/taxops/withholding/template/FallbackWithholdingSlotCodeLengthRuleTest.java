package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackWithholdingSlotCodeLengthRule rule = new FallbackWithholdingSlotCodeLengthRule(3600);
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
