package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalStatutoryReturnMetricTest {
    @Test
    void startsInIdle() {
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("code-332", "label-771");
        assertEquals(GlobalStatutoryReturnMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("code-332", "label-771");
        try {
            item.moveTo(GlobalStatutoryReturnMetricStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalStatutoryReturnMetricStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalStatutoryReturnMetric item = GlobalStatutoryReturnMetrics.newGlobalStatutoryReturnMetric("code-332", "label-771");
        item.setStatus(GlobalStatutoryReturnMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalStatutoryReturnMetricStatus.IDLE), "move");
    }
}
