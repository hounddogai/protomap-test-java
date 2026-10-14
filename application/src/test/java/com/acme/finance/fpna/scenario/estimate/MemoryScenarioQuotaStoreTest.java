package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioQuotaStore store = ScenarioQuotaStores.newMemoryScenarioQuotaStore();
        ScenarioQuota item = ScenarioQuotas.newScenarioQuota("code-4", "name-156");
        store.save(item);
        ScenarioQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
