package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCashPositionBundleTest {
    @Test
    void startsInCreated() {
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("code-859", "name-633");
        assertEquals(ManualCashPositionBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("code-859", "name-633");
        try {
            item.moveTo(ManualCashPositionBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCashPositionBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualCashPositionBundle item = ManualCashPositionBundles.newManualCashPositionBundle("code-859", "name-633");
        item.setStatus(ManualCashPositionBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCashPositionBundleStatus.CREATED), "move");
    }
}
