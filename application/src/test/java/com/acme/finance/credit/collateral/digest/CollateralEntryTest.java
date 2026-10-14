package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralEntryTest {
    @Test
    void startsInProposed() {
        CollateralEntry item = CollateralEntries.newCollateralEntry("code-221", "name-2");
        assertEquals(CollateralEntryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        CollateralEntry item = CollateralEntries.newCollateralEntry("code-221", "name-2");
        try {
            item.moveTo(CollateralEntryStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralEntryStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CollateralEntry item = CollateralEntries.newCollateralEntry("code-221", "name-2");
        item.setStatus(CollateralEntryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralEntryStatus.PROPOSED), "move");
    }
}
