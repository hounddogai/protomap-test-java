package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalRequestTest {
    @Test
    void startsInNew() {
        RenewalRequest item = RenewalRequests.newRenewalRequest("code-211", "name-153");
        assertEquals(RenewalRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RenewalRequest item = RenewalRequests.newRenewalRequest("code-211", "name-153");
        try {
            item.moveTo(RenewalRequestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalRequestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RenewalRequest item = RenewalRequests.newRenewalRequest("code-211", "name-153");
        item.setStatus(RenewalRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalRequestStatus.NEW), "move");
    }
}
