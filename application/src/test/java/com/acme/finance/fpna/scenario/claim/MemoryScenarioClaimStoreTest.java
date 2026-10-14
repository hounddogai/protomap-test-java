package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioClaimStore store = ScenarioClaimStores.newMemoryScenarioClaimStore();
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("code-688", "title-828");
        store.save(item);
        ScenarioClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
