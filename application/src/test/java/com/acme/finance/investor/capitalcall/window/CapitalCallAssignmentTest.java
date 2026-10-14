package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAssignmentTest {
    @Test
    void startsInNew() {
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("code-757", "name-716");
        assertEquals(CapitalCallAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("code-757", "name-716");
        try {
            item.moveTo(CapitalCallAssignmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallAssignmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("code-757", "name-716");
        item.setStatus(CapitalCallAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallAssignmentStatus.NEW), "move");
    }
}
