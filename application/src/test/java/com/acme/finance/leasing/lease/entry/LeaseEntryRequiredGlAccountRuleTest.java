package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEntryRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        LeaseEntryRequiredGlAccountRule rule = new LeaseEntryRequiredGlAccountRule("lease entry needs an entry");
        LeaseEntry item = LeaseEntries.newLeaseEntry("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
