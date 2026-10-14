package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionRequestTest {
    @Test
    void startsInPlanned() {
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("code-180", "name-485");
        assertEquals(PendingCashPositionRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("code-180", "name-485");
        try {
            item.moveTo(PendingCashPositionRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCashPositionRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("code-180", "name-485");
        item.setStatus(PendingCashPositionRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCashPositionRequestStatus.PLANNED), "move");
    }
}
