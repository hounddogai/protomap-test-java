package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalExposureSnapshotCodeLengthRule rule = new RegionalExposureSnapshotCodeLengthRule(255);
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
