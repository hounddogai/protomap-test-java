package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalNexusCycleTest {
    @Test
    void startsInDraft() {
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("code-588", "name-847");
        assertEquals(SeasonalNexusCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("code-588", "name-847");
        try {
            item.moveTo(SeasonalNexusCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalNexusCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("code-588", "name-847");
        item.setStatus(SeasonalNexusCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalNexusCycleStatus.DRAFT), "move");
    }
}
