package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioDraftStore store = ScenarioDraftStores.newMemoryScenarioDraftStore();
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        store.save(item);
        ScenarioDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
