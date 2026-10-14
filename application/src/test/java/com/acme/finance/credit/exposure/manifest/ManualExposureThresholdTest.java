package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualExposureThresholdTest {
    @Test
    void startsInIdle() {
        ManualExposureThreshold item = ManualExposureThresholds.newManualExposureThreshold("code-395", "name-462");
        assertEquals(ManualExposureThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ManualExposureThreshold item = ManualExposureThresholds.newManualExposureThreshold("code-395", "name-462");
        try {
            item.moveTo(ManualExposureThresholdStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualExposureThresholdStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ManualExposureThreshold item = ManualExposureThresholds.newManualExposureThreshold("code-395", "name-462");
        item.setStatus(ManualExposureThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualExposureThresholdStatus.IDLE), "move");
    }
}
