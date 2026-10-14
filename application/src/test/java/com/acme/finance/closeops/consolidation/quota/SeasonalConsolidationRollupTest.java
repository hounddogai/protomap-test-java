package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupTest {
    @Test
    void startsInOpen() {
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        assertEquals(SeasonalConsolidationRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        try {
            item.moveTo(SeasonalConsolidationRollupStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalConsolidationRollupStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        item.setStatus(SeasonalConsolidationRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalConsolidationRollupStatus.OPEN), "move");
    }
}
