package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCashPositionBundleTest {
    @Test
    void startsInProposed() {
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("code-661", "title-786");
        assertEquals(PendingCashPositionBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("code-661", "title-786");
        try {
            item.moveTo(PendingCashPositionBundleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCashPositionBundleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("code-661", "title-786");
        item.setStatus(PendingCashPositionBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCashPositionBundleStatus.PROPOSED), "move");
    }
}
