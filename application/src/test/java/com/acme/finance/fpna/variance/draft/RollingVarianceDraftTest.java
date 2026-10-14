package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVarianceDraftTest {
    @Test
    void startsInIdle() {
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("code-118", "name-541");
        assertEquals(RollingVarianceDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("code-118", "name-541");
        try {
            item.moveTo(RollingVarianceDraftStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingVarianceDraftStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("code-118", "name-541");
        item.setStatus(RollingVarianceDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingVarianceDraftStatus.IDLE), "move");
    }
}
