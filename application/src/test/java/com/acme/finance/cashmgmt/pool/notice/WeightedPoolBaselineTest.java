package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPoolBaselineTest {
    @Test
    void startsInDraft() {
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        assertEquals(WeightedPoolBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        try {
            item.moveTo(WeightedPoolBaselineStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPoolBaselineStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        item.setStatus(WeightedPoolBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPoolBaselineStatus.DRAFT), "move");
    }
}
