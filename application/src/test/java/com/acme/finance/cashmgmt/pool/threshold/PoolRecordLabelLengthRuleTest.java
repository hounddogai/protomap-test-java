package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolRecordLabelLengthRule rule = new PoolRecordLabelLengthRule(1000);
        PoolRecord item = PoolRecords.newPoolRecord("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
