package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SpendLimitBatchNameLengthRule rule = new SpendLimitBatchNameLengthRule(120);
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
