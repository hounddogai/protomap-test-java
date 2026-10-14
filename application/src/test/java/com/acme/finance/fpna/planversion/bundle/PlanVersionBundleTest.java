package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionBundleTest {
    @Test
    void startsInPlanned() {
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("code-504", "label-274");
        assertEquals(PlanVersionBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("code-504", "label-274");
        try {
            item.moveTo(PlanVersionBundleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionBundleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("code-504", "label-274");
        item.setStatus(PlanVersionBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionBundleStatus.PLANNED), "move");
    }
}
