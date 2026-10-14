package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalExposureSnapshotRequiredCodeRule rule = new RegionalExposureSnapshotRequiredCodeRule("regional exposure snapshot needs this field");
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
