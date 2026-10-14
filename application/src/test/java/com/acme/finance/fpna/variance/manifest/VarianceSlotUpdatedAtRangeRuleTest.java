package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceSlotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        VarianceSlotUpdatedAtRangeRule rule = new VarianceSlotUpdatedAtRangeRule(16, 255);
        VarianceSlot item = VarianceSlots.newVarianceSlot("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
