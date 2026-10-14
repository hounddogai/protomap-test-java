package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        StandalonePriceSnapshotVersionRangeRule rule = new StandalonePriceSnapshotVersionRangeRule(1000, 1000);
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
