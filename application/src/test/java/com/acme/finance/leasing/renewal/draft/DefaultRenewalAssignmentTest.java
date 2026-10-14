package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultRenewalAssignmentTest {
    @Test
    void startsInIdle() {
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        assertEquals(DefaultRenewalAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        try {
            item.moveTo(DefaultRenewalAssignmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultRenewalAssignmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultRenewalAssignment item = DefaultRenewalAssignments.newDefaultRenewalAssignment("code-654", "title-564");
        item.setStatus(DefaultRenewalAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultRenewalAssignmentStatus.IDLE), "move");
    }
}
