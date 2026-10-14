package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationCheckpointVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        GlobalAllocationCheckpointVersionRangeRule rule = new GlobalAllocationCheckpointVersionRangeRule(255, 86400);
        GlobalAllocationCheckpoint item = GlobalAllocationCheckpoints.newGlobalAllocationCheckpoint("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
