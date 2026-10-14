package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        ManualLeaseQuotaCategoryLengthRule rule = new ManualLeaseQuotaCategoryLengthRule(255);
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("x", "y");
        item.setCategory("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
