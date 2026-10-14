package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverSnapshotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AdaptiveDriverSnapshotUpdatedAtRangeRule rule = new AdaptiveDriverSnapshotUpdatedAtRangeRule(16, 80);
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
