package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRequestTest {
    @Test
    void startsInIdle() {
        ConsolidationRequest item = ConsolidationRequests.newConsolidationRequest("code-567", "label-278");
        assertEquals(ConsolidationRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ConsolidationRequest item = ConsolidationRequests.newConsolidationRequest("code-567", "label-278");
        try {
            item.moveTo(ConsolidationRequestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationRequestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ConsolidationRequest item = ConsolidationRequests.newConsolidationRequest("code-567", "label-278");
        item.setStatus(ConsolidationRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationRequestStatus.IDLE), "move");
    }
}
