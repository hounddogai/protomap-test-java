package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        StandalonePriceSnapshotSequenceRangeRule rule = new StandalonePriceSnapshotSequenceRangeRule(1000, 1000);
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
