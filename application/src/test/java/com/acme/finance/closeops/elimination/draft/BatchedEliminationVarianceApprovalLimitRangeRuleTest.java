package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        BatchedEliminationVarianceApprovalLimitRangeRule rule = new BatchedEliminationVarianceApprovalLimitRangeRule(6.9, 4133.6);
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("x", "y");
        item.setApprovalLimit(4135.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
