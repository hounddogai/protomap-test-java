package com.acme.finance.taxops.withholding.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientWithholdingPlanTest {
    @Test
    void startsInNew() {
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("code-388", "name-339");
        assertEquals(LenientWithholdingPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("code-388", "name-339");
        try {
            item.moveTo(LenientWithholdingPlanStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientWithholdingPlanStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientWithholdingPlan item = LenientWithholdingPlans.newLenientWithholdingPlan("code-388", "name-339");
        item.setStatus(LenientWithholdingPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientWithholdingPlanStatus.NEW), "move");
    }
}
