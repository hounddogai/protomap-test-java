package com.acme.finance.investor.commitment.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCommitmentBaselineTest {
    @Test
    void startsInPlanned() {
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("code-412", "name-37");
        assertEquals(WeightedCommitmentBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("code-412", "name-37");
        try {
            item.moveTo(WeightedCommitmentBaselineStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCommitmentBaselineStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedCommitmentBaseline item = WeightedCommitmentBaselines.newWeightedCommitmentBaseline("code-412", "name-37");
        item.setStatus(WeightedCommitmentBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCommitmentBaselineStatus.PLANNED), "move");
    }
}
