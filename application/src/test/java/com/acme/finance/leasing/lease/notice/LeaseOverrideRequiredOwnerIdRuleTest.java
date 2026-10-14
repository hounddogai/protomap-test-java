package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseOverrideRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LeaseOverrideRequiredOwnerIdRule rule = new LeaseOverrideRequiredOwnerIdRule("lease override needs a value");
        LeaseOverride item = LeaseOverrides.newLeaseOverride("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
