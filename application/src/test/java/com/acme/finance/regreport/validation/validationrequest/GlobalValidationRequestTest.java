package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalValidationRequestTest {
    @Test
    void startsInIdle() {
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("code-565", "title-336");
        assertEquals(GlobalValidationRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("code-565", "title-336");
        try {
            item.moveTo(GlobalValidationRequestStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalValidationRequestStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("code-565", "title-336");
        item.setStatus(GlobalValidationRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalValidationRequestStatus.IDLE), "move");
    }
}
