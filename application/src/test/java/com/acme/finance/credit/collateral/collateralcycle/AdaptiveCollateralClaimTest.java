package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimTest {
    @Test
    void startsInIdle() {
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        assertEquals(AdaptiveCollateralClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        try {
            item.moveTo(AdaptiveCollateralClaimStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCollateralClaimStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        item.setStatus(AdaptiveCollateralClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCollateralClaimStatus.IDLE), "move");
    }
}
