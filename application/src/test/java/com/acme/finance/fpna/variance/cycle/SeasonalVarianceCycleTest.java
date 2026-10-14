package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleTest {
    @Test
    void startsInDraft() {
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("code-881", "name-791");
        assertEquals(SeasonalVarianceCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("code-881", "name-791");
        try {
            item.moveTo(SeasonalVarianceCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalVarianceCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("code-881", "name-791");
        item.setStatus(SeasonalVarianceCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalVarianceCycleStatus.DRAFT), "move");
    }
}
