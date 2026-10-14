package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPlanVersionItemRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingPlanVersionItemRequiredCodeRule rule = new PendingPlanVersionItemRequiredCodeRule("pending plan version item needs a value");
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
