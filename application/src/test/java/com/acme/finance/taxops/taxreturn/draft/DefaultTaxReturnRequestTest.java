package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestTest {
    @Test
    void startsInPlanned() {
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("code-203", "label-984");
        assertEquals(DefaultTaxReturnRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("code-203", "label-984");
        try {
            item.moveTo(DefaultTaxReturnRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxReturnRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("code-203", "label-984");
        item.setStatus(DefaultTaxReturnRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxReturnRequestStatus.PLANNED), "move");
    }
}
