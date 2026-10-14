package com.acme.finance.fpna.scenario.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackScenarioTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackScenarioTemplateStore store = FallbackScenarioTemplateStores.newMemoryFallbackScenarioTemplateStore();
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("code-966", "title-180");
        store.save(item);
        FallbackScenarioTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
