package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCollateralManifestTest {
    @Test
    void startsInPlanned() {
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("code-26", "label-386");
        assertEquals(CappedCollateralManifestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("code-26", "label-386");
        try {
            item.moveTo(CappedCollateralManifestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedCollateralManifestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedCollateralManifest item = CappedCollateralManifests.newCappedCollateralManifest("code-26", "label-386");
        item.setStatus(CappedCollateralManifestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedCollateralManifestStatus.PLANNED), "move");
    }
}
