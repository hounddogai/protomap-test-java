package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentTest {
    @Test
    void startsInRequested() {
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("code-374", "title-164");
        assertEquals(LenientCreditLineAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("code-374", "title-164");
        try {
            item.moveTo(LenientCreditLineAssignmentStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCreditLineAssignmentStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("code-374", "title-164");
        item.setStatus(LenientCreditLineAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCreditLineAssignmentStatus.REQUESTED), "move");
    }
}
