package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedLeaseNoticeRequiredCodeRule rule = new BatchedLeaseNoticeRequiredCodeRule("batched lease notice needs a value");
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
