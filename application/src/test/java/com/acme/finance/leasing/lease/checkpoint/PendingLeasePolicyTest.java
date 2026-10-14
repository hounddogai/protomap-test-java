package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeasePolicyTest {
    @Test
    void startsInNew() {
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("code-779", "name-310");
        assertEquals(PendingLeasePolicyStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("code-779", "name-310");
        try {
            item.moveTo(PendingLeasePolicyStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLeasePolicyStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("code-779", "name-310");
        item.setStatus(PendingLeasePolicyStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLeasePolicyStatus.NEW), "move");
    }
}
