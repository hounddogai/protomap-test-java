package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEntryGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LeaseEntryGlAccountLengthRule rule = new LeaseEntryGlAccountLengthRule(64);
        LeaseEntry item = LeaseEntries.newLeaseEntry("x", "y");
        item.setGlAccount("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
