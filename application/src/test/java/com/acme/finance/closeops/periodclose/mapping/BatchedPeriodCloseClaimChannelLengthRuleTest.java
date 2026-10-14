package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        BatchedPeriodCloseClaimChannelLengthRule rule = new BatchedPeriodCloseClaimChannelLengthRule(80);
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("x", "y");
        item.setChannel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
