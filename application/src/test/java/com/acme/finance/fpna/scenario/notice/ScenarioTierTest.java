package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioTierTest {
    @Test
    void startsInPlanned() {
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        assertEquals(ScenarioTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        try {
            item.moveTo(ScenarioTierStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioTierStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        item.setStatus(ScenarioTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioTierStatus.PLANNED), "move");
    }
}
