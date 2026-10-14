package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureMetricTest {
    @Test
    void startsInRequested() {
        ExposureMetric item = ExposureMetrics.newExposureMetric("code-346", "title-479");
        assertEquals(ExposureMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ExposureMetric item = ExposureMetrics.newExposureMetric("code-346", "title-479");
        try {
            item.moveTo(ExposureMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ExposureMetric item = ExposureMetrics.newExposureMetric("code-346", "title-479");
        item.setStatus(ExposureMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureMetricStatus.REQUESTED), "move");
    }
}
