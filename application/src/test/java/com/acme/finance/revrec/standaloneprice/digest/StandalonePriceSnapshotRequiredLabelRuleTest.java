package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StandalonePriceSnapshotRequiredLabelRule rule = new StandalonePriceSnapshotRequiredLabelRule("standalone price snapshot needs a value");
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
