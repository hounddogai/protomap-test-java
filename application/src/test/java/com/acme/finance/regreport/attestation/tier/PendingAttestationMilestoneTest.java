package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingAttestationMilestoneTest {
    @Test
    void startsInIdle() {
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("code-682", "name-511");
        assertEquals(PendingAttestationMilestoneStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("code-682", "name-511");
        try {
            item.moveTo(PendingAttestationMilestoneStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingAttestationMilestoneStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PendingAttestationMilestone item = PendingAttestationMilestones.newPendingAttestationMilestone("code-682", "name-511");
        item.setStatus(PendingAttestationMilestoneStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingAttestationMilestoneStatus.IDLE), "move");
    }
}
