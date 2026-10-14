package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryRightOfUseSnapshotRequiredNameRule rule = new PrimaryRightOfUseSnapshotRequiredNameRule("primary right of use snapshot needs an entry");
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
