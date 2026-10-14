package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCovenantTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedCovenantTargetRequiredLabelRule rule = new BatchedCovenantTargetRequiredLabelRule("batched covenant target needs an entry");
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
