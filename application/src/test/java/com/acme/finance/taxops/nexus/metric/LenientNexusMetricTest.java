package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientNexusMetricTest {
    @Test
    void startsInRequested() {
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("code-60", "label-347");
        assertEquals(LenientNexusMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("code-60", "label-347");
        try {
            item.moveTo(LenientNexusMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientNexusMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("code-60", "label-347");
        item.setStatus(LenientNexusMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientNexusMetricStatus.REQUESTED), "move");
    }
}
