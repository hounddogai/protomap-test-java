package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRecordTest {
    @Test
    void startsInProposed() {
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        assertEquals(LeaseRecordStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        try {
            item.moveTo(LeaseRecordStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseRecordStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        item.setStatus(LeaseRecordStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseRecordStatus.PROPOSED), "move");
    }
}
