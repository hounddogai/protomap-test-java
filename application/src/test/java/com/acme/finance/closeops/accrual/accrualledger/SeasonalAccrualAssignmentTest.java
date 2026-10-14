package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAccrualAssignmentTest {
    @Test
    void startsInRequested() {
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        assertEquals(SeasonalAccrualAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        try {
            item.moveTo(SeasonalAccrualAssignmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalAccrualAssignmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        item.setStatus(SeasonalAccrualAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalAccrualAssignmentStatus.REQUESTED), "move");
    }
}
