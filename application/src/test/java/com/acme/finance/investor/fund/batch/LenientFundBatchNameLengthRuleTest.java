package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFundBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientFundBatchNameLengthRule rule = new LenientFundBatchNameLengthRule(86400);
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
