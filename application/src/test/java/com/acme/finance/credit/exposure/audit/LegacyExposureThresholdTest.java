package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyExposureThresholdTest {
    @Test
    void startsInPlanned() {
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("code-225", "name-390");
        assertEquals(LegacyExposureThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("code-225", "name-390");
        try {
            item.moveTo(LegacyExposureThresholdStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyExposureThresholdStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("code-225", "name-390");
        item.setStatus(LegacyExposureThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyExposureThresholdStatus.PLANNED), "move");
    }
}
