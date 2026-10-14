package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCovenantTargetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedCovenantTargetCodeLengthRule rule = new BatchedCovenantTargetCodeLengthRule(255);
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
