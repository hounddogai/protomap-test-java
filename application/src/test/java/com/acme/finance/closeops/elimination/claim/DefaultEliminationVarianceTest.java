package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceTest {
    @Test
    void startsInPlanned() {
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("code-637", "title-520");
        assertEquals(DefaultEliminationVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("code-637", "title-520");
        try {
            item.moveTo(DefaultEliminationVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultEliminationVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("code-637", "title-520");
        item.setStatus(DefaultEliminationVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultEliminationVarianceStatus.PLANNED), "move");
    }
}
