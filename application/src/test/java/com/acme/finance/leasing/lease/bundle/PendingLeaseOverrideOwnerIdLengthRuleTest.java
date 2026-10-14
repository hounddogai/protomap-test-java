package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseOverrideOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PendingLeaseOverrideOwnerIdLengthRule rule = new PendingLeaseOverrideOwnerIdLengthRule(1000);
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
