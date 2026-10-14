package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointTest {
    @Test
    void startsInDraft() {
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("code-275", "title-397");
        assertEquals(PendingProvisionCheckpointStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("code-275", "title-397");
        try {
            item.moveTo(PendingProvisionCheckpointStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingProvisionCheckpointStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("code-275", "title-397");
        item.setStatus(PendingProvisionCheckpointStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingProvisionCheckpointStatus.DRAFT), "move");
    }
}
