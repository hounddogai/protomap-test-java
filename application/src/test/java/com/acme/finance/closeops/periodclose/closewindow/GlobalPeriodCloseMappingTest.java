package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseMappingTest {
    @Test
    void startsInRequested() {
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("code-320", "title-175");
        assertEquals(GlobalPeriodCloseMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("code-320", "title-175");
        try {
            item.moveTo(GlobalPeriodCloseMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPeriodCloseMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("code-320", "title-175");
        item.setStatus(GlobalPeriodCloseMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPeriodCloseMappingStatus.REQUESTED), "move");
    }
}
