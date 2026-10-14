package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureBundleTest {
    @Test
    void startsInDraft() {
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        assertEquals(TieredExposureBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        try {
            item.moveTo(TieredExposureBundleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredExposureBundleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        item.setStatus(TieredExposureBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredExposureBundleStatus.DRAFT), "move");
    }
}
