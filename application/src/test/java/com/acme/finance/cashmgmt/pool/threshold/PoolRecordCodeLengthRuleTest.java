package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolRecordCodeLengthRule rule = new PoolRecordCodeLengthRule(120);
        PoolRecord item = PoolRecords.newPoolRecord("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
