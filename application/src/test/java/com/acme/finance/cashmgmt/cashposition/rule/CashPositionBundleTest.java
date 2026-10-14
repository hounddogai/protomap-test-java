package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionBundleTest {
    @Test
    void startsInCreated() {
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("code-517", "name-219");
        assertEquals(CashPositionBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("code-517", "name-219");
        try {
            item.moveTo(CashPositionBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CashPositionBundle item = CashPositionBundles.newCashPositionBundle("code-517", "name-219");
        item.setStatus(CashPositionBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionBundleStatus.CREATED), "move");
    }
}
