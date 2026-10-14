package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSweepNoticeTest {
    @Test
    void startsInProposed() {
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        assertEquals(PendingSweepNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        try {
            item.moveTo(PendingSweepNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingSweepNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("code-765", "name-39");
        item.setStatus(PendingSweepNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingSweepNoticeStatus.PROPOSED), "move");
    }
}
