package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseEstimateTest {
    @Test
    void startsInDraft() {
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        assertEquals(LeaseEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        try {
            item.moveTo(LeaseEstimateStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseEstimateStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        item.setStatus(LeaseEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseEstimateStatus.DRAFT), "move");
    }
}
