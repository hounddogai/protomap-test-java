package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseDraftTest {
    @Test
    void startsInIdle() {
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("code-31", "name-152");
        assertEquals(RightOfUseDraftStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("code-31", "name-152");
        try {
            item.moveTo(RightOfUseDraftStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseDraftStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("code-31", "name-152");
        item.setStatus(RightOfUseDraftStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseDraftStatus.IDLE), "move");
    }
}
