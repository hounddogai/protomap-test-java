package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionNoticeTest {
    @Test
    void startsInProposed() {
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("code-83", "name-725");
        assertEquals(BatchedPlanVersionNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("code-83", "name-725");
        try {
            item.moveTo(BatchedPlanVersionNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPlanVersionNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedPlanVersionNotice item = BatchedPlanVersionNotices.newBatchedPlanVersionNotice("code-83", "name-725");
        item.setStatus(BatchedPlanVersionNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPlanVersionNoticeStatus.PROPOSED), "move");
    }
}
