package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioExceptionTest {
    @Test
    void startsInIdle() {
        ScenarioException item = ScenarioExceptions.newScenarioException("code-310", "title-428");
        assertEquals(ScenarioExceptionStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        ScenarioException item = ScenarioExceptions.newScenarioException("code-310", "title-428");
        try {
            item.moveTo(ScenarioExceptionStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioExceptionStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioException item = ScenarioExceptions.newScenarioException("code-310", "title-428");
        item.setStatus(ScenarioExceptionStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioExceptionStatus.IDLE), "move");
    }
}
