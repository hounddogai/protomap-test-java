package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolRecordRequiredCodeRule rule = new PoolRecordRequiredCodeRule("pool record needs this field");
        PoolRecord item = PoolRecords.newPoolRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
