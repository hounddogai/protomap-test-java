package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedLeaseNoticeTest {
    @Test
    void startsInCreated() {
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("code-269", "label-618");
        assertEquals(BatchedLeaseNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("code-269", "label-618");
        try {
            item.moveTo(BatchedLeaseNoticeStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedLeaseNoticeStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedLeaseNotice item = BatchedLeaseNotices.newBatchedLeaseNotice("code-269", "label-618");
        item.setStatus(BatchedLeaseNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedLeaseNoticeStatus.CREATED), "move");
    }
}
