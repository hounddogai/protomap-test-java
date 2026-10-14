package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRollupTest {
    @Test
    void startsInOpen() {
        LeaseRollup item = LeaseRollups.newLeaseRollup("code-18", "name-428");
        assertEquals(LeaseRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LeaseRollup item = LeaseRollups.newLeaseRollup("code-18", "name-428");
        try {
            item.moveTo(LeaseRollupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseRollupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LeaseRollup item = LeaseRollups.newLeaseRollup("code-18", "name-428");
        item.setStatus(LeaseRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseRollupStatus.OPEN), "move");
    }
}
