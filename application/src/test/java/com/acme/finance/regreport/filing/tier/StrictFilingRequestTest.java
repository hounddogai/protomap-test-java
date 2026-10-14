package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingRequestTest {
    @Test
    void startsInNew() {
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("code-935", "title-881");
        assertEquals(StrictFilingRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("code-935", "title-881");
        try {
            item.moveTo(StrictFilingRequestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingRequestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("code-935", "title-881");
        item.setStatus(StrictFilingRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingRequestStatus.NEW), "move");
    }
}
