package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionPlanTest {
    @Test
    void startsInDraft() {
        LenientCashPositionPlan item = LenientCashPositionPlans.newLenientCashPositionPlan("code-850", "title-370");
        assertEquals(LenientCashPositionPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        LenientCashPositionPlan item = LenientCashPositionPlans.newLenientCashPositionPlan("code-850", "title-370");
        try {
            item.moveTo(LenientCashPositionPlanStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCashPositionPlanStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientCashPositionPlan item = LenientCashPositionPlans.newLenientCashPositionPlan("code-850", "title-370");
        item.setStatus(LenientCashPositionPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCashPositionPlanStatus.DRAFT), "move");
    }
}
