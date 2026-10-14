package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        VarianceSlotCodeLengthRule rule = new VarianceSlotCodeLengthRule(3600);
        VarianceSlot item = VarianceSlots.newVarianceSlot("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
