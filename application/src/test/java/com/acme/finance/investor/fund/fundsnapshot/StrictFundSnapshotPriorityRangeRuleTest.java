package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFundSnapshotPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        StrictFundSnapshotPriorityRangeRule rule = new StrictFundSnapshotPriorityRangeRule(16, 1000);
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
