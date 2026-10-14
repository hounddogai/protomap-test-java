package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallBatchQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        CapitalCallBatchQuantityRangeRule rule = new CapitalCallBatchQuantityRangeRule(64, 255);
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
