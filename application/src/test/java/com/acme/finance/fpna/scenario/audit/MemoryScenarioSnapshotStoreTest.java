package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioSnapshotStore store = ScenarioSnapshotStores.newMemoryScenarioSnapshotStore();
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        store.save(item);
        ScenarioSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
