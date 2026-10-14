package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureRollupTest {
    @Test
    void startsInProposed() {
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        assertEquals(PendingExposureRollupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        try {
            item.moveTo(PendingExposureRollupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingExposureRollupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        item.setStatus(PendingExposureRollupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingExposureRollupStatus.PROPOSED), "move");
    }
}
