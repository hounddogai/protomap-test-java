package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        RegionalFilingSnapshotRequiredOwnerIdRule rule = new RegionalFilingSnapshotRequiredOwnerIdRule("regional filing snapshot needs an entry");
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
