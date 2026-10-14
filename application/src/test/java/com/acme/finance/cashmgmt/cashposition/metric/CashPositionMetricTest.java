package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionMetricTest {
    @Test
    void startsInIdle() {
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("code-12", "name-926");
        assertEquals(CashPositionMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("code-12", "name-926");
        try {
            item.moveTo(CashPositionMetricStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionMetricStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("code-12", "name-926");
        item.setStatus(CashPositionMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionMetricStatus.IDLE), "move");
    }
}
