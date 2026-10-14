package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSnapshotThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        RightOfUseSnapshotThresholdRangeRule rule = new RightOfUseSnapshotThresholdRangeRule(3.0, 2618.9);
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("x", "y");
        item.setThreshold(2620.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
