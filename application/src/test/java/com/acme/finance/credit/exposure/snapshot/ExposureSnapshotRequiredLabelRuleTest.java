package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ExposureSnapshotRequiredLabelRule rule = new ExposureSnapshotRequiredLabelRule("exposure snapshot needs this field");
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
