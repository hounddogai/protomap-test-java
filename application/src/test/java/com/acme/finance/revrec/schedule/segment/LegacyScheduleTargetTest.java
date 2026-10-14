package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScheduleTargetTest {
    @Test
    void startsInCreated() {
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("code-152", "name-513");
        assertEquals(LegacyScheduleTargetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("code-152", "name-513");
        try {
            item.moveTo(LegacyScheduleTargetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyScheduleTargetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("code-152", "name-513");
        item.setStatus(LegacyScheduleTargetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyScheduleTargetStatus.CREATED), "move");
    }
}
