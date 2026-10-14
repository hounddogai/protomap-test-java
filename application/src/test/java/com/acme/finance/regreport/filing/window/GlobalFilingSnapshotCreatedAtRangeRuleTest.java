package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        GlobalFilingSnapshotCreatedAtRangeRule rule = new GlobalFilingSnapshotCreatedAtRangeRule(80, 1000);
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
