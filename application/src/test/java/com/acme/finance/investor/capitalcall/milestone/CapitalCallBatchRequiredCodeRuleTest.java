package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallBatchRequiredCodeRule rule = new CapitalCallBatchRequiredCodeRule("capital call batch needs a value");
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
