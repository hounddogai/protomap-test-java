package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralRollupTest {
    @Test
    void startsInRequested() {
        CollateralRollup item = CollateralRollups.newCollateralRollup("code-851", "name-974");
        assertEquals(CollateralRollupStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CollateralRollup item = CollateralRollups.newCollateralRollup("code-851", "name-974");
        try {
            item.moveTo(CollateralRollupStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralRollupStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CollateralRollup item = CollateralRollups.newCollateralRollup("code-851", "name-974");
        item.setStatus(CollateralRollupStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralRollupStatus.REQUESTED), "move");
    }
}
