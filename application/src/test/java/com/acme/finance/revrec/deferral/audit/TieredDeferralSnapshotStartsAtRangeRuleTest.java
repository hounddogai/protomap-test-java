package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        TieredDeferralSnapshotStartsAtRangeRule rule = new TieredDeferralSnapshotStartsAtRangeRule(16, 64);
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
