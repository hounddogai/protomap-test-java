package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientFundBatchSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        LenientFundBatchSourceLengthRule rule = new LenientFundBatchSourceLengthRule(3600);
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("x", "y");
        item.setSource("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
