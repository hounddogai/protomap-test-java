package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioSlotStore store = ScenarioSlotStores.newMemoryScenarioSlotStore();
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("code-274", "name-155");
        store.save(item);
        ScenarioSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
