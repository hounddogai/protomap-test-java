package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseBaselineTest {
    @Test
    void startsInRequested() {
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("code-178", "name-997");
        assertEquals(LeaseBaselineStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("code-178", "name-997");
        try {
            item.moveTo(LeaseBaselineStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseBaselineStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("code-178", "name-997");
        item.setStatus(LeaseBaselineStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseBaselineStatus.REQUESTED), "move");
    }
}
