package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPlanVersionBundleTest {
    @Test
    void startsInRequested() {
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("code-216", "label-520");
        assertEquals(ManualPlanVersionBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("code-216", "label-520");
        try {
            item.moveTo(ManualPlanVersionBundleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualPlanVersionBundleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ManualPlanVersionBundle item = ManualPlanVersionBundles.newManualPlanVersionBundle("code-216", "label-520");
        item.setStatus(ManualPlanVersionBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualPlanVersionBundleStatus.REQUESTED), "move");
    }
}
