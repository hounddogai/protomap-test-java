package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingRequestTest {
    @Test
    void startsInNew() {
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("code-354", "name-361");
        assertEquals(WithholdingRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("code-354", "name-361");
        try {
            item.moveTo(WithholdingRequestStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingRequestStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("code-354", "name-361");
        item.setStatus(WithholdingRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingRequestStatus.NEW), "move");
    }
}
