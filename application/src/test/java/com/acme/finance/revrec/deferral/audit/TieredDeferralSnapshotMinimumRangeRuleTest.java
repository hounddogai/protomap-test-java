package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TieredDeferralSnapshotMinimumRangeRule rule = new TieredDeferralSnapshotMinimumRangeRule(1.6, 2822.0);
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("x", "y");
        item.setMinimum(2823.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
