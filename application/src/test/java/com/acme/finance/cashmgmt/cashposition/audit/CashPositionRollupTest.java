package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRollupTest {
    @Test
    void startsInCreated() {
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("code-283", "name-467");
        assertEquals(CashPositionRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("code-283", "name-467");
        try {
            item.moveTo(CashPositionRollupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionRollupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("code-283", "name-467");
        item.setStatus(CashPositionRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionRollupStatus.CREATED), "move");
    }
}
