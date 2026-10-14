package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedFilingSnapshotRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        WeightedFilingSnapshotRegionLengthRule rule = new WeightedFilingSnapshotRegionLengthRule(120);
        WeightedFilingSnapshot item = WeightedFilingSnapshots.newWeightedFilingSnapshot("x", "y");
        item.setRegion("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
