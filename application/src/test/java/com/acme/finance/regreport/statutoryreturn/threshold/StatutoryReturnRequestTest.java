package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnRequestTest {
    @Test
    void startsInProposed() {
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("code-905", "label-635");
        assertEquals(StatutoryReturnRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("code-905", "label-635");
        try {
            item.moveTo(StatutoryReturnRequestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnRequestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("code-905", "label-635");
        item.setStatus(StatutoryReturnRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnRequestStatus.PROPOSED), "move");
    }
}
