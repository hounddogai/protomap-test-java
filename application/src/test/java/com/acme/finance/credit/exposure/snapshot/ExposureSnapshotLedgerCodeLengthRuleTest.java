package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureSnapshotLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ExposureSnapshotLedgerCodeLengthRule rule = new ExposureSnapshotLedgerCodeLengthRule(120);
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
