package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolThresholdTest {
    @Test
    void startsInOpen() {
        PoolThreshold item = PoolThresholds.newPoolThreshold("code-848", "title-371");
        assertEquals(PoolThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PoolThreshold item = PoolThresholds.newPoolThreshold("code-848", "title-371");
        try {
            item.moveTo(PoolThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolThreshold item = PoolThresholds.newPoolThreshold("code-848", "title-371");
        item.setStatus(PoolThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolThresholdStatus.OPEN), "move");
    }
}
