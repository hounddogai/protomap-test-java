package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanTest {
    @Test
    void startsInIdle() {
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        assertEquals(RollingRemeasurementPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        try {
            item.moveTo(RollingRemeasurementPlanStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRemeasurementPlanStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("code-348", "title-852");
        item.setStatus(RollingRemeasurementPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRemeasurementPlanStatus.IDLE), "move");
    }
}
