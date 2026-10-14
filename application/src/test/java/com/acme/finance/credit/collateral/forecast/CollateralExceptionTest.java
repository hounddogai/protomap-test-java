package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralExceptionTest {
    @Test
    void startsInRequested() {
        CollateralException item = CollateralExceptions.newCollateralException("code-256", "title-995");
        assertEquals(CollateralExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        CollateralException item = CollateralExceptions.newCollateralException("code-256", "title-995");
        try {
            item.moveTo(CollateralExceptionStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralExceptionStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CollateralException item = CollateralExceptions.newCollateralException("code-256", "title-995");
        item.setStatus(CollateralExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralExceptionStatus.REQUESTED), "move");
    }
}
