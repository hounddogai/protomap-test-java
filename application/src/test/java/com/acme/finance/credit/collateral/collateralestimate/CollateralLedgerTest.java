package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralLedgerTest {
    @Test
    void startsInPlanned() {
        CollateralLedger item = CollateralLedgers.newCollateralLedger("code-747", "name-8");
        assertEquals(CollateralLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CollateralLedger item = CollateralLedgers.newCollateralLedger("code-747", "name-8");
        try {
            item.moveTo(CollateralLedgerStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralLedgerStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CollateralLedger item = CollateralLedgers.newCollateralLedger("code-747", "name-8");
        item.setStatus(CollateralLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralLedgerStatus.PLANNED), "move");
    }
}
