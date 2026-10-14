package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCollateralRollupTest {
    @Test
    void startsInDraft() {
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("code-119", "label-959");
        assertEquals(CappedCollateralRollupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("code-119", "label-959");
        try {
            item.moveTo(CappedCollateralRollupStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedCollateralRollupStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("code-119", "label-959");
        item.setStatus(CappedCollateralRollupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedCollateralRollupStatus.DRAFT), "move");
    }
}
