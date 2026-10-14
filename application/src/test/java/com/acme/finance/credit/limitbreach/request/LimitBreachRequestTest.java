package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachRequestTest {
    @Test
    void startsInRequested() {
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("code-80", "label-330");
        assertEquals(LimitBreachRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("code-80", "label-330");
        try {
            item.moveTo(LimitBreachRequestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachRequestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("code-80", "label-330");
        item.setStatus(LimitBreachRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachRequestStatus.REQUESTED), "move");
    }
}
