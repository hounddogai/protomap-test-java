package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCreditLineAssignmentTest {
    @Test
    void startsInCreated() {
        LegacyCreditLineAssignment item = LegacyCreditLineAssignments.newLegacyCreditLineAssignment("code-907", "name-436");
        assertEquals(LegacyCreditLineAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LegacyCreditLineAssignment item = LegacyCreditLineAssignments.newLegacyCreditLineAssignment("code-907", "name-436");
        try {
            item.moveTo(LegacyCreditLineAssignmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCreditLineAssignmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyCreditLineAssignment item = LegacyCreditLineAssignments.newLegacyCreditLineAssignment("code-907", "name-436");
        item.setStatus(LegacyCreditLineAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCreditLineAssignmentStatus.CREATED), "move");
    }
}
