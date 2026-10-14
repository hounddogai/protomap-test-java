package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LeaseQuotaRequiredLabelRule rule = new LeaseQuotaRequiredLabelRule("lease quota needs this field");
        LeaseQuota item = LeaseQuotas.newLeaseQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
