package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ManualLeaseQuotaCreatedAtRangeRule rule = new ManualLeaseQuotaCreatedAtRangeRule(80, 86400);
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
