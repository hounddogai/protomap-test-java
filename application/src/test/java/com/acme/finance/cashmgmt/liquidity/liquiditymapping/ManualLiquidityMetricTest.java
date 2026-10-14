package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLiquidityMetricTest {
    @Test
    void startsInPlanned() {
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("code-105", "name-1");
        assertEquals(ManualLiquidityMetricStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("code-105", "name-1");
        try {
            item.moveTo(ManualLiquidityMetricStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLiquidityMetricStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("code-105", "name-1");
        item.setStatus(ManualLiquidityMetricStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLiquidityMetricStatus.PLANNED), "move");
    }
}
