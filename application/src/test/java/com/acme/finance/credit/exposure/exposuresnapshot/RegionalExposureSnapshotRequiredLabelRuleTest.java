package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalExposureSnapshotRequiredLabelRule rule = new RegionalExposureSnapshotRequiredLabelRule("regional exposure snapshot needs a value");
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
