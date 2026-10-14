package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneTest {
    @Test
    void startsInOpen() {
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("code-296", "title-999");
        assertEquals(CappedScenarioMilestoneStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("code-296", "title-999");
        try {
            item.moveTo(CappedScenarioMilestoneStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedScenarioMilestoneStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("code-296", "title-999");
        item.setStatus(CappedScenarioMilestoneStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedScenarioMilestoneStatus.OPEN), "move");
    }
}
