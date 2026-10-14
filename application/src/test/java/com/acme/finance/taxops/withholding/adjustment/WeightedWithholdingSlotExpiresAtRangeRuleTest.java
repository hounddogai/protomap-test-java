package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingSlotExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        WeightedWithholdingSlotExpiresAtRangeRule rule = new WeightedWithholdingSlotExpiresAtRangeRule(64, 80);
        WeightedWithholdingSlot item = WeightedWithholdingSlots.newWeightedWithholdingSlot("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
