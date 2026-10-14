package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BatchedPeriodCloseClaimRequiredChannelRule rule = new BatchedPeriodCloseClaimRequiredChannelRule("batched period close claim needs an entry");
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
