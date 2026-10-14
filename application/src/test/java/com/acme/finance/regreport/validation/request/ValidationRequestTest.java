package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRequestTest {
    @Test
    void startsInIdle() {
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        assertEquals(ValidationRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        try {
            item.moveTo(ValidationRequestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationRequestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ValidationRequest item = ValidationRequests.newValidationRequest("code-566", "title-811");
        item.setStatus(ValidationRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationRequestStatus.IDLE), "move");
    }
}
