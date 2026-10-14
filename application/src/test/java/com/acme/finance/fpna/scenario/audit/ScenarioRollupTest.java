package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioRollupTest {
    @Test
    void startsInIdle() {
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("code-989", "label-963");
        assertEquals(ScenarioRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("code-989", "label-963");
        try {
            item.moveTo(ScenarioRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioRollup item = ScenarioRollups.newScenarioRollup("code-989", "label-963");
        item.setStatus(ScenarioRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioRollupStatus.IDLE), "move");
    }
}
