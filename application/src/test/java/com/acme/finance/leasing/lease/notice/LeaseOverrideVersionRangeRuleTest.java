package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseOverrideVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LeaseOverrideVersionRangeRule rule = new LeaseOverrideVersionRangeRule(1000, 86400);
        LeaseOverride item = LeaseOverrides.newLeaseOverride("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
