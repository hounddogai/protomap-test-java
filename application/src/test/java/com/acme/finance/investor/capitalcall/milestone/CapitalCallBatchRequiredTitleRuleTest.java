package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CapitalCallBatchRequiredTitleRule rule = new CapitalCallBatchRequiredTitleRule("capital call batch needs an entry");
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
