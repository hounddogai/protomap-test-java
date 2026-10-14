package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        PrimaryRightOfUseSnapshotFiscalPeriodLengthRule rule = new PrimaryRightOfUseSnapshotFiscalPeriodLengthRule(80);
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
