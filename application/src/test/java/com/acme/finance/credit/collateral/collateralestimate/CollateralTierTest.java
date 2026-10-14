package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralTierTest {
    @Test
    void startsInPlanned() {
        CollateralTier item = CollateralTiers.newCollateralTier("code-904", "label-846");
        assertEquals(CollateralTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CollateralTier item = CollateralTiers.newCollateralTier("code-904", "label-846");
        try {
            item.moveTo(CollateralTierStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralTierStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CollateralTier item = CollateralTiers.newCollateralTier("code-904", "label-846");
        item.setStatus(CollateralTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralTierStatus.PLANNED), "move");
    }
}
