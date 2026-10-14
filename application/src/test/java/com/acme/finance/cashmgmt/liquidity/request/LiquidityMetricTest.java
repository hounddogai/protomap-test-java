package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityMetricTest {
    @Test
    void startsInCreated() {
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("code-519", "name-214");
        assertEquals(LiquidityMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("code-519", "name-214");
        try {
            item.moveTo(LiquidityMetricStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityMetricStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("code-519", "name-214");
        item.setStatus(LiquidityMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityMetricStatus.CREATED), "move");
    }
}
