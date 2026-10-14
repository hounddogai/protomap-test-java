package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementQuotaTest {
    @Test
    void startsInIdle() {
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("code-83", "name-471");
        assertEquals(RemeasurementQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("code-83", "name-471");
        try {
            item.moveTo(RemeasurementQuotaStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementQuotaStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementQuota item = RemeasurementQuotas.newRemeasurementQuota("code-83", "name-471");
        item.setStatus(RemeasurementQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementQuotaStatus.IDLE), "move");
    }
}
