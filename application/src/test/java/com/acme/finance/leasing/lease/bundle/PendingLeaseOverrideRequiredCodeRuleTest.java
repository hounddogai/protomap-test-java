package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingLeaseOverrideRequiredCodeRule rule = new PendingLeaseOverrideRequiredCodeRule("pending lease override needs an entry");
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
