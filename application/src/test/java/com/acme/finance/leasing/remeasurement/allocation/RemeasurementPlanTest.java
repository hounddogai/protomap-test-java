package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementPlanTest {
    @Test
    void startsInDraft() {
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        assertEquals(RemeasurementPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        try {
            item.moveTo(RemeasurementPlanStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementPlanStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("code-471", "title-205");
        item.setStatus(RemeasurementPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementPlanStatus.DRAFT), "move");
    }
}
