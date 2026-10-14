package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDriverSnapshotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AdaptiveDriverSnapshotCeilingRangeRule rule = new AdaptiveDriverSnapshotCeilingRangeRule(7.8, 2850.4);
        AdaptiveDriverSnapshot item = AdaptiveDriverSnapshots.newAdaptiveDriverSnapshot("x", "y");
        item.setCeiling(2851.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
