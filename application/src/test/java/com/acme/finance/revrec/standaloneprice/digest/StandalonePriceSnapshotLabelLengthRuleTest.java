package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StandalonePriceSnapshotLabelLengthRule rule = new StandalonePriceSnapshotLabelLengthRule(3600);
        StandalonePriceSnapshot item = StandalonePriceSnapshots.newStandalonePriceSnapshot("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
