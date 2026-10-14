package com.acme.finance.credit.collateral.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralClaimTest {
    @Test
    void startsInIdle() {
        CollateralClaim item = CollateralClaims.newCollateralClaim("code-564", "name-820");
        assertEquals(CollateralClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        CollateralClaim item = CollateralClaims.newCollateralClaim("code-564", "name-820");
        try {
            item.moveTo(CollateralClaimStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralClaimStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CollateralClaim item = CollateralClaims.newCollateralClaim("code-564", "name-820");
        item.setStatus(CollateralClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralClaimStatus.IDLE), "move");
    }
}
