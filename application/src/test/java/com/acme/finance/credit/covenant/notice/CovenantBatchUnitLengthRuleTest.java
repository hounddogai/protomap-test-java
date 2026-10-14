package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBatchUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        CovenantBatchUnitLengthRule rule = new CovenantBatchUnitLengthRule(86400);
        CovenantBatch item = CovenantBatches.newCovenantBatch("x", "y");
        item.setUnit("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
