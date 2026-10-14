package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseEntryTest {
    @Test
    void startsInRequested() {
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("code-850", "title-452");
        assertEquals(RightOfUseEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("code-850", "title-452");
        try {
            item.moveTo(RightOfUseEntryStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseEntryStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("code-850", "title-452");
        item.setStatus(RightOfUseEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseEntryStatus.REQUESTED), "move");
    }
}
