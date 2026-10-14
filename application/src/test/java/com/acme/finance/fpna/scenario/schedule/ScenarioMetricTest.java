package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioMetricTest {
    @Test
    void startsInCreated() {
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("code-629", "title-378");
        assertEquals(ScenarioMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("code-629", "title-378");
        try {
            item.moveTo(ScenarioMetricStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioMetricStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("code-629", "title-378");
        item.setStatus(ScenarioMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioMetricStatus.CREATED), "move");
    }
}
