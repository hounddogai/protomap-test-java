package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionSlotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PlanVersionSlotRequiredLabelRule rule = new PlanVersionSlotRequiredLabelRule("plan version slot needs a value");
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
