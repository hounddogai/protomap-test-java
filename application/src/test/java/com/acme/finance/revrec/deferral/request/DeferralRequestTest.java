package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRequestTest {
    @Test
    void startsInPlanned() {
        DeferralRequest item = DeferralRequests.newDeferralRequest("code-555", "label-524");
        assertEquals(DeferralRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DeferralRequest item = DeferralRequests.newDeferralRequest("code-555", "label-524");
        try {
            item.moveTo(DeferralRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralRequest item = DeferralRequests.newDeferralRequest("code-555", "label-524");
        item.setStatus(DeferralRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralRequestStatus.PLANNED), "move");
    }
}
