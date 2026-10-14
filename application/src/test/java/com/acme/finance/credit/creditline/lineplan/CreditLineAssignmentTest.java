package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAssignmentTest {
    @Test
    void startsInOpen() {
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        assertEquals(CreditLineAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        try {
            item.moveTo(CreditLineAssignmentStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineAssignmentStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("code-379", "title-611");
        item.setStatus(CreditLineAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineAssignmentStatus.OPEN), "move");
    }
}
