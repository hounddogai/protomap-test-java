package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalScenarioVarianceTest {
    @Test
    void startsInOpen() {
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("code-986", "label-310");
        assertEquals(GlobalScenarioVarianceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("code-986", "label-310");
        try {
            item.moveTo(GlobalScenarioVarianceStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalScenarioVarianceStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("code-986", "label-310");
        item.setStatus(GlobalScenarioVarianceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalScenarioVarianceStatus.OPEN), "move");
    }
}
