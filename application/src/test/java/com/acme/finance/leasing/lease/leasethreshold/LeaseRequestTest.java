package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseRequestTest {
    @Test
    void startsInDraft() {
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        assertEquals(LeaseRequestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        try {
            item.moveTo(LeaseRequestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseRequestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        item.setStatus(LeaseRequestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseRequestStatus.DRAFT), "move");
    }
}
