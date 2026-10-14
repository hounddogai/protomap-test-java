package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationThresholdAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CappedAllocationThresholdAttemptsRangeRule rule = new CappedAllocationThresholdAttemptsRangeRule(120, 1000);
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
