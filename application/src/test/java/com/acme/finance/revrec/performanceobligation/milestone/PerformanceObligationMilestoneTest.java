package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationMilestoneTest {
    @Test
    void startsInProposed() {
        PerformanceObligationMilestone item = PerformanceObligationMilestones.newPerformanceObligationMilestone("code-274", "name-840");
        assertEquals(PerformanceObligationMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PerformanceObligationMilestone item = PerformanceObligationMilestones.newPerformanceObligationMilestone("code-274", "name-840");
        try {
            item.moveTo(PerformanceObligationMilestoneStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationMilestoneStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PerformanceObligationMilestone item = PerformanceObligationMilestones.newPerformanceObligationMilestone("code-274", "name-840");
        item.setStatus(PerformanceObligationMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationMilestoneStatus.PROPOSED), "move");
    }
}
