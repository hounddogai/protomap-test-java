package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseDigestTest {
    @Test
    void startsInPlanned() {
        LeaseDigest item = LeaseDigests.newLeaseDigest("code-155", "name-786");
        assertEquals(LeaseDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LeaseDigest item = LeaseDigests.newLeaseDigest("code-155", "name-786");
        try {
            item.moveTo(LeaseDigestStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseDigestStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LeaseDigest item = LeaseDigests.newLeaseDigest("code-155", "name-786");
        item.setStatus(LeaseDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseDigestStatus.PLANNED), "move");
    }
}
