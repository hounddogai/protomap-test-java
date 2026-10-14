package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RegionalExposureSnapshotMinimumRangeRule rule = new RegionalExposureSnapshotMinimumRangeRule(5.7, 1309.9);
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("x", "y");
        item.setMinimum(1311.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
