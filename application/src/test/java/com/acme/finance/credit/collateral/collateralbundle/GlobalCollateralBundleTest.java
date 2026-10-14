package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCollateralBundleTest {
    @Test
    void startsInNew() {
        GlobalCollateralBundle item = GlobalCollateralBundles.newGlobalCollateralBundle("code-697", "title-951");
        assertEquals(GlobalCollateralBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalCollateralBundle item = GlobalCollateralBundles.newGlobalCollateralBundle("code-697", "title-951");
        try {
            item.moveTo(GlobalCollateralBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCollateralBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalCollateralBundle item = GlobalCollateralBundles.newGlobalCollateralBundle("code-697", "title-951");
        item.setStatus(GlobalCollateralBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCollateralBundleStatus.NEW), "move");
    }
}
