package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverPlanTest {
    @Test
    void startsInPlanned() {
        DriverPlan item = DriverPlans.newDriverPlan("code-234", "title-768");
        assertEquals(DriverPlanStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DriverPlan item = DriverPlans.newDriverPlan("code-234", "title-768");
        try {
            item.moveTo(DriverPlanStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverPlanStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DriverPlan item = DriverPlans.newDriverPlan("code-234", "title-768");
        item.setStatus(DriverPlanStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverPlanStatus.PLANNED), "move");
    }
}
