package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRequestTest {
    @Test
    void startsInRequested() {
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        assertEquals(CashPositionRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        try {
            item.moveTo(CashPositionRequestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionRequestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        item.setStatus(CashPositionRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionRequestStatus.REQUESTED), "move");
    }
}
