package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseOverrideOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LeaseOverrideOwnerIdLengthRule rule = new LeaseOverrideOwnerIdLengthRule(64);
        LeaseOverride item = LeaseOverrides.newLeaseOverride("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
