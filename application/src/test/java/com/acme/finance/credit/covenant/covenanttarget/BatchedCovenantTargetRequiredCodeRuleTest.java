package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCovenantTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedCovenantTargetRequiredCodeRule rule = new BatchedCovenantTargetRequiredCodeRule("batched covenant target needs a value");
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
