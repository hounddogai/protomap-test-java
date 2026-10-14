package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryScheduleBatchTitleLengthRule rule = new PrimaryScheduleBatchTitleLengthRule(64);
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
