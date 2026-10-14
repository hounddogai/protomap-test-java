package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallBatchTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CapitalCallBatchTitleLengthRule rule = new CapitalCallBatchTitleLengthRule(32);
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
