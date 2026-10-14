package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAssignmentTest {
    @Test
    void startsInDraft() {
        ProvisionAssignment item = ProvisionAssignments.newProvisionAssignment("code-908", "label-468");
        assertEquals(ProvisionAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ProvisionAssignment item = ProvisionAssignments.newProvisionAssignment("code-908", "label-468");
        try {
            item.moveTo(ProvisionAssignmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionAssignmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ProvisionAssignment item = ProvisionAssignments.newProvisionAssignment("code-908", "label-468");
        item.setStatus(ProvisionAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionAssignmentStatus.DRAFT), "move");
    }
}
