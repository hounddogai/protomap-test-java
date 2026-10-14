package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitBatchTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SpendLimitBatchTitleLengthRule rule = new SpendLimitBatchTitleLengthRule(1000);
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
