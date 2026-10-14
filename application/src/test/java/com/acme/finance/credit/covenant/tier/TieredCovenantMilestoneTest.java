package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCovenantMilestoneTest {
    @Test
    void startsInDraft() {
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("code-905", "name-455");
        assertEquals(TieredCovenantMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("code-905", "name-455");
        try {
            item.moveTo(TieredCovenantMilestoneStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCovenantMilestoneStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TieredCovenantMilestone item = TieredCovenantMilestones.newTieredCovenantMilestone("code-905", "name-455");
        item.setStatus(TieredCovenantMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCovenantMilestoneStatus.DRAFT), "move");
    }
}
