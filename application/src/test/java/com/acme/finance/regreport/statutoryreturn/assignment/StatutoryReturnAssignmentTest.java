package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentTest {
    @Test
    void startsInCreated() {
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        assertEquals(StatutoryReturnAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        try {
            item.moveTo(StatutoryReturnAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("code-524", "title-822");
        item.setStatus(StatutoryReturnAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnAssignmentStatus.CREATED), "move");
    }
}
