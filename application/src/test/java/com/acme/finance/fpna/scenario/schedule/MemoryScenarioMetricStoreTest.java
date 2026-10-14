package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioMetricStore store = ScenarioMetricStores.newMemoryScenarioMetricStore();
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("code-629", "title-378");
        store.save(item);
        ScenarioMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
