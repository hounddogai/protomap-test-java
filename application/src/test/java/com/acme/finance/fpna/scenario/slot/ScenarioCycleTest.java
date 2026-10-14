package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioCycleTest {
    @Test
    void startsInProposed() {
        ScenarioCycle item = ScenarioCycles.newScenarioCycle("code-426", "name-405");
        assertEquals(ScenarioCycleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScenarioCycle item = ScenarioCycles.newScenarioCycle("code-426", "name-405");
        try {
            item.moveTo(ScenarioCycleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioCycleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScenarioCycle item = ScenarioCycles.newScenarioCycle("code-426", "name-405");
        item.setStatus(ScenarioCycleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioCycleStatus.PROPOSED), "move");
    }
}
