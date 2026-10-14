package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionSlotMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PlanVersionSlotMarginRangeRule rule = new PlanVersionSlotMarginRangeRule(2.5, 439.4);
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("x", "y");
        item.setMargin(440.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
