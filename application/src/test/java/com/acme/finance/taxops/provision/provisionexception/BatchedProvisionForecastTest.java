package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedProvisionForecastTest {
    @Test
    void startsInRequested() {
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("code-149", "label-764");
        assertEquals(BatchedProvisionForecastStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("code-149", "label-764");
        try {
            item.moveTo(BatchedProvisionForecastStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedProvisionForecastStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("code-149", "label-764");
        item.setStatus(BatchedProvisionForecastStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedProvisionForecastStatus.REQUESTED), "move");
    }
}
