package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedLeaseNoticeRequiredLabelRule rule = new BatchedLeaseNoticeRequiredLabelRule("batched lease notice needs a value");
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
