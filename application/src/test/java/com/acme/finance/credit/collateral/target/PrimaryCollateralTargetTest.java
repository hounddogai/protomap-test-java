package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCollateralTargetTest {
    @Test
    void startsInRequested() {
        PrimaryCollateralTarget item = PrimaryCollateralTargets.newPrimaryCollateralTarget("code-175", "title-527");
        assertEquals(PrimaryCollateralTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PrimaryCollateralTarget item = PrimaryCollateralTargets.newPrimaryCollateralTarget("code-175", "title-527");
        try {
            item.moveTo(PrimaryCollateralTargetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCollateralTargetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryCollateralTarget item = PrimaryCollateralTargets.newPrimaryCollateralTarget("code-175", "title-527");
        item.setStatus(PrimaryCollateralTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCollateralTargetStatus.REQUESTED), "move");
    }
}
