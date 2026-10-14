package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupTest {
    @Test
    void startsInOpen() {
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        assertEquals(FallbackConsolidationRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        try {
            item.moveTo(FallbackConsolidationRollupStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackConsolidationRollupStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("code-157", "title-302");
        item.setStatus(FallbackConsolidationRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackConsolidationRollupStatus.OPEN), "move");
    }
}
