package com.acme.finance.fpna.variance.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceMilestoneTest {
    @Test
    void startsInOpen() {
        VarianceMilestone item = VarianceMilestones.newVarianceMilestone("code-795", "name-931");
        assertEquals(VarianceMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        VarianceMilestone item = VarianceMilestones.newVarianceMilestone("code-795", "name-931");
        try {
            item.moveTo(VarianceMilestoneStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceMilestoneStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VarianceMilestone item = VarianceMilestones.newVarianceMilestone("code-795", "name-931");
        item.setStatus(VarianceMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceMilestoneStatus.OPEN), "move");
    }
}
