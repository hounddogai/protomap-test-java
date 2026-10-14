package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureThresholdTest {
    @Test
    void startsInPlanned() {
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("code-964", "label-257");
        assertEquals(ExposureThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("code-964", "label-257");
        try {
            item.moveTo(ExposureThresholdStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureThresholdStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("code-964", "label-257");
        item.setStatus(ExposureThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureThresholdStatus.PLANNED), "move");
    }
}
