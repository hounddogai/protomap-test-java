package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowTest {
    @Test
    void startsInIdle() {
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        assertEquals(DefaultScenarioWindowStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        try {
            item.moveTo(DefaultScenarioWindowStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultScenarioWindowStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        item.setStatus(DefaultScenarioWindowStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultScenarioWindowStatus.IDLE), "move");
    }
}
