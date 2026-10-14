package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanTest {
    @Test
    void startsInPlanned() {
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("code-75", "label-531");
        assertEquals(StrictTaxLotPlanStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("code-75", "label-531");
        try {
            item.moveTo(StrictTaxLotPlanStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxLotPlanStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("code-75", "label-531");
        item.setStatus(StrictTaxLotPlanStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxLotPlanStatus.PLANNED), "move");
    }
}
