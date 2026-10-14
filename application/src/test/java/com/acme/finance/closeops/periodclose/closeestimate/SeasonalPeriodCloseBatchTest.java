package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchTest {
    @Test
    void startsInCreated() {
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("code-238", "title-742");
        assertEquals(SeasonalPeriodCloseBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("code-238", "title-742");
        try {
            item.moveTo(SeasonalPeriodCloseBatchStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPeriodCloseBatchStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("code-238", "title-742");
        item.setStatus(SeasonalPeriodCloseBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPeriodCloseBatchStatus.CREATED), "move");
    }
}
