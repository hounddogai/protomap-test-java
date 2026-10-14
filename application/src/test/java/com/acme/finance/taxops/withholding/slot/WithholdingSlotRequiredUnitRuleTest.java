package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingSlotRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        WithholdingSlotRequiredUnitRule rule = new WithholdingSlotRequiredUnitRule("withholding slot needs an entry");
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
