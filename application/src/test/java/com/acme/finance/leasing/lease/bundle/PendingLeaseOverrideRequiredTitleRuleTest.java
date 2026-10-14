package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingLeaseOverrideRequiredTitleRule rule = new PendingLeaseOverrideRequiredTitleRule("pending lease override needs a value");
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
