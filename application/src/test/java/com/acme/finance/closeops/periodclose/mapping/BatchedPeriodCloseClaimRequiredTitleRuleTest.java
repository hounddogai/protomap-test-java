package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedPeriodCloseClaimRequiredTitleRule rule = new BatchedPeriodCloseClaimRequiredTitleRule("batched period close claim needs this field");
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
