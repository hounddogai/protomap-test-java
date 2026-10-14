package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSnapshotAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DeferralSnapshotAmountRangeRule rule = new DeferralSnapshotAmountRangeRule(7.3, 512.0);
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("x", "y");
        item.setAmount(513.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
