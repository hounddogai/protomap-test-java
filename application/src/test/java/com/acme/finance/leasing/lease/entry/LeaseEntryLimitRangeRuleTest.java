package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseEntryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        LeaseEntryLimitRangeRule rule = new LeaseEntryLimitRangeRule(16, 255);
        LeaseEntry item = LeaseEntries.newLeaseEntry("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
