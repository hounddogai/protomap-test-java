package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBaselineTest {
    @Test
    void startsInIdle() {
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("code-327", "title-585");
        assertEquals(RemeasurementBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("code-327", "title-585");
        try {
            item.moveTo(RemeasurementBaselineStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementBaselineStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("code-327", "title-585");
        item.setStatus(RemeasurementBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementBaselineStatus.IDLE), "move");
    }
}
