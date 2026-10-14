package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentTest {
    @Test
    void startsInIdle() {
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("code-838", "name-400");
        assertEquals(RegionalRenewalAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("code-838", "name-400");
        try {
            item.moveTo(RegionalRenewalAssignmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalRenewalAssignmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("code-838", "name-400");
        item.setStatus(RegionalRenewalAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalRenewalAssignmentStatus.IDLE), "move");
    }
}
