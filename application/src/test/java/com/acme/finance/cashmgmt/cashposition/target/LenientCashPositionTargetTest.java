package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetTest {
    @Test
    void startsInPlanned() {
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        assertEquals(LenientCashPositionTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        try {
            item.moveTo(LenientCashPositionTargetStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCashPositionTargetStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        item.setStatus(LenientCashPositionTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCashPositionTargetStatus.PLANNED), "move");
    }
}
