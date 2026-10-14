package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantBatchCodeLengthRule rule = new CovenantBatchCodeLengthRule(120);
        CovenantBatch item = CovenantBatches.newCovenantBatch("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
