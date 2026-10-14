package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitBatchChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        SpendLimitBatchChannelLengthRule rule = new SpendLimitBatchChannelLengthRule(86400);
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
