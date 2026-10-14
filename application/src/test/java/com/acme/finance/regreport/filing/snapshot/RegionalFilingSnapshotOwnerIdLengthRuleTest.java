package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RegionalFilingSnapshotOwnerIdLengthRule rule = new RegionalFilingSnapshotOwnerIdLengthRule(3600);
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
