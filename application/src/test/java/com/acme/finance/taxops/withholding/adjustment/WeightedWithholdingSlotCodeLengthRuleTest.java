package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedWithholdingSlotCodeLengthRule rule = new WeightedWithholdingSlotCodeLengthRule(120);
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
