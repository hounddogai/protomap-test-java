package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolMilestoneTest {
    @Test
    void startsInOpen() {
        PoolMilestone item = PoolMilestones.newPoolMilestone("code-159", "name-757");
        assertEquals(PoolMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PoolMilestone item = PoolMilestones.newPoolMilestone("code-159", "name-757");
        try {
            item.moveTo(PoolMilestoneStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolMilestoneStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PoolMilestone item = PoolMilestones.newPoolMilestone("code-159", "name-757");
        item.setStatus(PoolMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolMilestoneStatus.OPEN), "move");
    }
}
