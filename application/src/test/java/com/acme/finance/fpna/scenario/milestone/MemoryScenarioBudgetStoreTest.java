package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioBudgetStore store = ScenarioBudgetStores.newMemoryScenarioBudgetStore();
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("code-570", "label-840");
        store.save(item);
        ScenarioBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
