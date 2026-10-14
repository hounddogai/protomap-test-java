package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNexusScheduleTest {
    @Test
    void startsInDraft() {
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        assertEquals(FallbackNexusScheduleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        try {
            item.moveTo(FallbackNexusScheduleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackNexusScheduleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackNexusSchedule item = FallbackNexusSchedules.newFallbackNexusSchedule("code-19", "name-859");
        item.setStatus(FallbackNexusScheduleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackNexusScheduleStatus.DRAFT), "move");
    }
}
