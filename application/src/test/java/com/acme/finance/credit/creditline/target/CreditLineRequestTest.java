package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRequestTest {
    @Test
    void startsInRequested() {
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("code-457", "title-668");
        assertEquals(CreditLineRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("code-457", "title-668");
        try {
            item.moveTo(CreditLineRequestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineRequestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("code-457", "title-668");
        item.setStatus(CreditLineRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineRequestStatus.REQUESTED), "move");
    }
}
