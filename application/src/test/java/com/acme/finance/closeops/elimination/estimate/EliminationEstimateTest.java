package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationEstimateTest {
    @Test
    void startsInIdle() {
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("code-183", "name-547");
        assertEquals(EliminationEstimateStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("code-183", "name-547");
        try {
            item.moveTo(EliminationEstimateStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationEstimateStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        EliminationEstimate item = EliminationEstimates.newEliminationEstimate("code-183", "name-547");
        item.setStatus(EliminationEstimateStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationEstimateStatus.IDLE), "move");
    }
}
