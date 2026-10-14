package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerTest {
    @Test
    void startsInProposed() {
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("code-694", "name-472");
        assertEquals(GlobalCollateralLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("code-694", "name-472");
        try {
            item.moveTo(GlobalCollateralLedgerStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCollateralLedgerStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("code-694", "name-472");
        item.setStatus(GlobalCollateralLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCollateralLedgerStatus.PROPOSED), "move");
    }
}
