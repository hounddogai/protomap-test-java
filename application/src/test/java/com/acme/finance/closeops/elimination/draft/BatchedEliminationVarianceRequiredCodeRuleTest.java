package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedEliminationVarianceRequiredCodeRule rule = new BatchedEliminationVarianceRequiredCodeRule("batched elimination variance needs an entry");
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
