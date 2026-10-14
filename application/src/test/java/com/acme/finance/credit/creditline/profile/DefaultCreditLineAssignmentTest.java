package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentTest {
    @Test
    void startsInIdle() {
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("code-875", "label-35");
        assertEquals(DefaultCreditLineAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("code-875", "label-35");
        try {
            item.moveTo(DefaultCreditLineAssignmentStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCreditLineAssignmentStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("code-875", "label-35");
        item.setStatus(DefaultCreditLineAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCreditLineAssignmentStatus.IDLE), "move");
    }
}
