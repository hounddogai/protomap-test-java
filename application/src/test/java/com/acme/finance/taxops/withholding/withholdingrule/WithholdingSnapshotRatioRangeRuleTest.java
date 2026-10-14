package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSnapshotRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        WithholdingSnapshotRatioRangeRule rule = new WithholdingSnapshotRatioRangeRule(3.6, 1644.3);
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("x", "y");
        item.setRatio(1645.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
