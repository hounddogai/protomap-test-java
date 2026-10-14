package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusMetricTest {
    @Test
    void startsInRequested() {
        NexusMetric item = NexusMetrics.newNexusMetric("code-406", "label-777");
        assertEquals(NexusMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        NexusMetric item = NexusMetrics.newNexusMetric("code-406", "label-777");
        try {
            item.moveTo(NexusMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusMetric item = NexusMetrics.newNexusMetric("code-406", "label-777");
        item.setStatus(NexusMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusMetricStatus.REQUESTED), "move");
    }
}
