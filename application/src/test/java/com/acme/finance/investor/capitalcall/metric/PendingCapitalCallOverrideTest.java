package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideTest {
    @Test
    void startsInRequested() {
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("code-181", "label-211");
        assertEquals(PendingCapitalCallOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("code-181", "label-211");
        try {
            item.moveTo(PendingCapitalCallOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCapitalCallOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("code-181", "label-211");
        item.setStatus(PendingCapitalCallOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCapitalCallOverrideStatus.REQUESTED), "move");
    }
}
