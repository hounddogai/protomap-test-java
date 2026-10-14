package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseWindowTest {
    @Test
    void startsInDraft() {
        LeaseWindow item = LeaseWindows.newLeaseWindow("code-280", "name-97");
        assertEquals(LeaseWindowStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LeaseWindow item = LeaseWindows.newLeaseWindow("code-280", "name-97");
        try {
            item.moveTo(LeaseWindowStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseWindowStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseWindow item = LeaseWindows.newLeaseWindow("code-280", "name-97");
        item.setStatus(LeaseWindowStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseWindowStatus.DRAFT), "move");
    }
}
