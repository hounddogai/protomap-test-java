package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastPlanTest {
    @Test
    void startsInDraft() {
        ForecastPlan item = ForecastPlans.newForecastPlan("code-772", "label-968");
        assertEquals(ForecastPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ForecastPlan item = ForecastPlans.newForecastPlan("code-772", "label-968");
        try {
            item.moveTo(ForecastPlanStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastPlanStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ForecastPlan item = ForecastPlans.newForecastPlan("code-772", "label-968");
        item.setStatus(ForecastPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastPlanStatus.DRAFT), "move");
    }
}
