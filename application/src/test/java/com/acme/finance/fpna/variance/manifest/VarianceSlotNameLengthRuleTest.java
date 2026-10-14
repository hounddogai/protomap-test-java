package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        VarianceSlotNameLengthRule rule = new VarianceSlotNameLengthRule(3600);
        VarianceSlot item = VarianceSlots.newVarianceSlot("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
