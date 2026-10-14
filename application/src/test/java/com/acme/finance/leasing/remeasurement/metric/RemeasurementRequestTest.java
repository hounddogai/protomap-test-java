package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRequestTest {
    @Test
    void startsInCreated() {
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        assertEquals(RemeasurementRequestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        try {
            item.moveTo(RemeasurementRequestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementRequestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        item.setStatus(RemeasurementRequestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementRequestStatus.CREATED), "move");
    }
}
