package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSummaryTest {
    @Test
    void startsInIdle() {
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("code-928", "name-135");
        assertEquals(ScenarioSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("code-928", "name-135");
        try {
            item.moveTo(ScenarioSummaryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioSummaryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("code-928", "name-135");
        item.setStatus(ScenarioSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioSummaryStatus.IDLE), "move");
    }
}
