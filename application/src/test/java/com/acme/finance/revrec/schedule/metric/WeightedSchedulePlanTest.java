package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSchedulePlanTest {
    @Test
    void startsInDraft() {
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("code-423", "title-68");
        assertEquals(WeightedSchedulePlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("code-423", "title-68");
        try {
            item.moveTo(WeightedSchedulePlanStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSchedulePlanStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("code-423", "title-68");
        item.setStatus(WeightedSchedulePlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSchedulePlanStatus.DRAFT), "move");
    }
}
