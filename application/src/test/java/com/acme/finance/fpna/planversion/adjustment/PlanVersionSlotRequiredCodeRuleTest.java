package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionSlotRequiredCodeRule rule = new PlanVersionSlotRequiredCodeRule("plan version slot needs a value");
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
