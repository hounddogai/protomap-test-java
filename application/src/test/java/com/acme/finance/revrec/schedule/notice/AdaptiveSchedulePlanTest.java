package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveSchedulePlanTest {
    @Test
    void startsInOpen() {
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        assertEquals(AdaptiveSchedulePlanStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        try {
            item.moveTo(AdaptiveSchedulePlanStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveSchedulePlanStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveSchedulePlan item = AdaptiveSchedulePlans.newAdaptiveSchedulePlan("code-219", "name-527");
        item.setStatus(AdaptiveSchedulePlanStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveSchedulePlanStatus.OPEN), "move");
    }
}
