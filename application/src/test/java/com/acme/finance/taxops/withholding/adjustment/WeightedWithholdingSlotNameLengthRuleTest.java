package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedWithholdingSlotNameLengthRule rule = new WeightedWithholdingSlotNameLengthRule(32);
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
