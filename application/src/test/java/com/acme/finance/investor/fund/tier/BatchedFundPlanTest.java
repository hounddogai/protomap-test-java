package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFundPlanTest {
    @Test
    void startsInCreated() {
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("code-766", "label-936");
        assertEquals(BatchedFundPlanStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("code-766", "label-936");
        try {
            item.moveTo(BatchedFundPlanStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedFundPlanStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedFundPlan item = BatchedFundPlans.newBatchedFundPlan("code-766", "label-936");
        item.setStatus(BatchedFundPlanStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedFundPlanStatus.CREATED), "move");
    }
}
