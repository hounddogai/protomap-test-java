package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBatchSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        NavBatchSourceLengthRule rule = new NavBatchSourceLengthRule(3600);
        NavBatch item = NavBatches.newNavBatch("x", "y");
        item.setSource("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
