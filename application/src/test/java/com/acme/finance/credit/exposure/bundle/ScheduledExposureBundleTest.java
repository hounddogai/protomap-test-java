package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledExposureBundleTest {
    @Test
    void startsInProposed() {
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        assertEquals(ScheduledExposureBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        try {
            item.moveTo(ScheduledExposureBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledExposureBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        item.setStatus(ScheduledExposureBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledExposureBundleStatus.PROPOSED), "move");
    }
}
