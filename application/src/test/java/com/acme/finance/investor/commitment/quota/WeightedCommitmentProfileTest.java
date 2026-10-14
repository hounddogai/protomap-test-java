package com.acme.finance.investor.commitment.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCommitmentProfileTest {
    @Test
    void startsInPlanned() {
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        assertEquals(WeightedCommitmentProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        try {
            item.moveTo(WeightedCommitmentProfileStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCommitmentProfileStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedCommitmentProfile item = WeightedCommitmentProfiles.newWeightedCommitmentProfile("code-874", "name-241");
        item.setStatus(WeightedCommitmentProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCommitmentProfileStatus.PLANNED), "move");
    }
}
