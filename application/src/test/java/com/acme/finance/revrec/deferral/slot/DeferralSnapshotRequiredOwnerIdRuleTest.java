package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSnapshotRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        DeferralSnapshotRequiredOwnerIdRule rule = new DeferralSnapshotRequiredOwnerIdRule("deferral snapshot needs an entry");
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
