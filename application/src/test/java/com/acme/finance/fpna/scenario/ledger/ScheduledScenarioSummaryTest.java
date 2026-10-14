package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScenarioSummaryTest {
    @Test
    void startsInPlanned() {
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("code-675", "title-411");
        assertEquals(ScheduledScenarioSummaryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("code-675", "title-411");
        try {
            item.moveTo(ScheduledScenarioSummaryStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledScenarioSummaryStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("code-675", "title-411");
        item.setStatus(ScheduledScenarioSummaryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledScenarioSummaryStatus.PLANNED), "move");
    }
}
