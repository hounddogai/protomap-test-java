package com.acme.finance.revrec.schedule.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleClaimTest {
    @Test
    void startsInPlanned() {
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("code-473", "title-57");
        assertEquals(ScheduleClaimStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("code-473", "title-57");
        try {
            item.moveTo(ScheduleClaimStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleClaimStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduleClaim item = ScheduleClaims.newScheduleClaim("code-473", "title-57");
        item.setStatus(ScheduleClaimStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleClaimStatus.PLANNED), "move");
    }
}
