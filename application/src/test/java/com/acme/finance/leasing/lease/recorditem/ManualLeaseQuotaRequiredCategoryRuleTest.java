package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ManualLeaseQuotaRequiredCategoryRule rule = new ManualLeaseQuotaRequiredCategoryRule("manual lease quota needs this field");
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
