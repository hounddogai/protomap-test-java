package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseQuotaCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        LeaseQuotaCategoryLengthRule rule = new LeaseQuotaCategoryLengthRule(32);
        LeaseQuota item = LeaseQuotas.newLeaseQuota("x", "y");
        item.setCategory("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
