package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioCycleTest {
    @Test
    void startsInPlanned() {
        RollingScenarioCycle item = RollingScenarioCycles.newRollingScenarioCycle("code-86", "name-933");
        assertEquals(RollingScenarioCycleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RollingScenarioCycle item = RollingScenarioCycles.newRollingScenarioCycle("code-86", "name-933");
        try {
            item.moveTo(RollingScenarioCycleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingScenarioCycleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingScenarioCycle item = RollingScenarioCycles.newRollingScenarioCycle("code-86", "name-933");
        item.setStatus(RollingScenarioCycleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingScenarioCycleStatus.PLANNED), "move");
    }
}
