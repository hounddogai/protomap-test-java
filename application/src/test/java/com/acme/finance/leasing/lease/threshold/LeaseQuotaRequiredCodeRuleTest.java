package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseQuotaRequiredCodeRule rule = new LeaseQuotaRequiredCodeRule("lease quota needs an entry");
        LeaseQuota item = LeaseQuotas.newLeaseQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
