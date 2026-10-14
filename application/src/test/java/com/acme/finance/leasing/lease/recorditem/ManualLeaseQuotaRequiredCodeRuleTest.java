package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualLeaseQuotaRequiredCodeRule rule = new ManualLeaseQuotaRequiredCodeRule("manual lease quota needs a value");
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
