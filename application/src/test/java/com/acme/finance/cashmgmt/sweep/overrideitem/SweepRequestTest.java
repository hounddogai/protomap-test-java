package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepRequestTest {
    @Test
    void startsInRequested() {
        SweepRequest item = SweepRequests.newSweepRequest("code-7", "title-820");
        assertEquals(SweepRequestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SweepRequest item = SweepRequests.newSweepRequest("code-7", "title-820");
        try {
            item.moveTo(SweepRequestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepRequestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SweepRequest item = SweepRequests.newSweepRequest("code-7", "title-820");
        item.setStatus(SweepRequestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepRequestStatus.REQUESTED), "move");
    }
}
