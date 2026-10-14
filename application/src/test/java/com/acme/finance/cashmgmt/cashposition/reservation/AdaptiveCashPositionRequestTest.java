package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestTest {
    @Test
    void startsInCreated() {
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("code-699", "label-170");
        assertEquals(AdaptiveCashPositionRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("code-699", "label-170");
        try {
            item.moveTo(AdaptiveCashPositionRequestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCashPositionRequestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("code-699", "label-170");
        item.setStatus(AdaptiveCashPositionRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCashPositionRequestStatus.CREATED), "move");
    }
}
