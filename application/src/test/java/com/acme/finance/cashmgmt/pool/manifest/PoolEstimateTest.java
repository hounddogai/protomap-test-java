package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolEstimateTest {
    @Test
    void startsInPlanned() {
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        assertEquals(PoolEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        try {
            item.moveTo(PoolEstimateStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolEstimateStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        item.setStatus(PoolEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolEstimateStatus.PLANNED), "move");
    }
}
