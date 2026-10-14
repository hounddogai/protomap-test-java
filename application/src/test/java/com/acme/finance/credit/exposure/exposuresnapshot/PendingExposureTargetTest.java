package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureTargetTest {
    @Test
    void startsInDraft() {
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        assertEquals(PendingExposureTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        try {
            item.moveTo(PendingExposureTargetStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingExposureTargetStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        item.setStatus(PendingExposureTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingExposureTargetStatus.DRAFT), "move");
    }
}
