package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        BatchedLeaseNoticeRateRangeRule rule = new BatchedLeaseNoticeRateRangeRule(5.4, 3304.6);
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("x", "y");
        item.setRate(3306.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
