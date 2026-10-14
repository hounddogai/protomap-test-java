package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeaseOverrideTest {
    @Test
    void startsInProposed() {
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("code-831", "title-109");
        assertEquals(PendingLeaseOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("code-831", "title-109");
        try {
            item.moveTo(PendingLeaseOverrideStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingLeaseOverrideStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingLeaseOverride item = PendingLeaseOverrides.newPendingLeaseOverride("code-831", "title-109");
        item.setStatus(PendingLeaseOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingLeaseOverrideStatus.PROPOSED), "move");
    }
}
