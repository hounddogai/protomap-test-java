package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioExceptionStore store = ScenarioExceptionStores.newMemoryScenarioExceptionStore();
        ScenarioException item = ScenarioExceptions.newScenarioException("code-310", "title-428");
        store.save(item);
        ScenarioException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
