package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ManualLeaseQuotaSequenceRangeRule rule = new ManualLeaseQuotaSequenceRangeRule(16, 80);
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("x", "y");
        item.setSequence(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
