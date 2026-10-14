package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingPlanTest {
    @Test
    void startsInNew() {
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        assertEquals(WeightedFilingPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        try {
            item.moveTo(WeightedFilingPlanStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedFilingPlanStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedFilingPlan item = WeightedFilingPlans.newWeightedFilingPlan("code-933", "title-550");
        item.setStatus(WeightedFilingPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedFilingPlanStatus.NEW), "move");
    }
}
