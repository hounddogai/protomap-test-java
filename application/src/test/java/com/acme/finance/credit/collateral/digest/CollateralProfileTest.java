package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralProfileTest {
    @Test
    void startsInCreated() {
        CollateralProfile item = CollateralProfiles.newCollateralProfile("code-947", "label-739");
        assertEquals(CollateralProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CollateralProfile item = CollateralProfiles.newCollateralProfile("code-947", "label-739");
        try {
            item.moveTo(CollateralProfileStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralProfileStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CollateralProfile item = CollateralProfiles.newCollateralProfile("code-947", "label-739");
        item.setStatus(CollateralProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralProfileStatus.CREATED), "move");
    }
}
