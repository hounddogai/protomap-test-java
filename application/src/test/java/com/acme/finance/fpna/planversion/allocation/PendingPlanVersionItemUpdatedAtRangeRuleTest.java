package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPlanVersionItemUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PendingPlanVersionItemUpdatedAtRangeRule rule = new PendingPlanVersionItemUpdatedAtRangeRule(80, 1000);
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
