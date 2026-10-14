package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepVarianceTest {
    @Test
    void startsInOpen() {
        SweepVariance item = SweepVariances.newSweepVariance("code-179", "name-13");
        assertEquals(SweepVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        SweepVariance item = SweepVariances.newSweepVariance("code-179", "name-13");
        try {
            item.moveTo(SweepVarianceStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepVarianceStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SweepVariance item = SweepVariances.newSweepVariance("code-179", "name-13");
        item.setStatus(SweepVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepVarianceStatus.OPEN), "move");
    }
}
