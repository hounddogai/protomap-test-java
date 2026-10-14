package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseOverrideTest {
    @Test
    void startsInNew() {
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        assertEquals(LeaseOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        try {
            item.moveTo(LeaseOverrideStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseOverrideStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        item.setStatus(LeaseOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseOverrideStatus.NEW), "move");
    }
}
