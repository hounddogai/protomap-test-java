package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeTest {
    @Test
    void startsInProposed() {
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("code-399", "name-289");
        assertEquals(BatchedCovenantNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("code-399", "name-289");
        try {
            item.moveTo(BatchedCovenantNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCovenantNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("code-399", "name-289");
        item.setStatus(BatchedCovenantNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCovenantNoticeStatus.PROPOSED), "move");
    }
}
