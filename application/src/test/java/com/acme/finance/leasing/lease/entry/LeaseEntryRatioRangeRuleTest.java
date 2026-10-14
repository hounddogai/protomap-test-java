package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseEntryRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        LeaseEntryRatioRangeRule rule = new LeaseEntryRatioRangeRule(8.0, 3648.6);
        LeaseEntry item = LeaseEntries.newLeaseEntry("x", "y");
        item.setRatio(3650.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
