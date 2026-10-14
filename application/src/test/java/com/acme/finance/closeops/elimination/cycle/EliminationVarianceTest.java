package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationVarianceTest {
    @Test
    void startsInNew() {
        EliminationVariance item = EliminationVariances.newEliminationVariance("code-493", "name-258");
        assertEquals(EliminationVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        EliminationVariance item = EliminationVariances.newEliminationVariance("code-493", "name-258");
        try {
            item.moveTo(EliminationVarianceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationVarianceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        EliminationVariance item = EliminationVariances.newEliminationVariance("code-493", "name-258");
        item.setStatus(EliminationVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationVarianceStatus.NEW), "move");
    }
}
