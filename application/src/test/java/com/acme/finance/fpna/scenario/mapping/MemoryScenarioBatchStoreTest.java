package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioBatchStore store = ScenarioBatchStores.newMemoryScenarioBatchStore();
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("code-109", "label-268");
        store.save(item);
        ScenarioBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
