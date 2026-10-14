package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingScenarioBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingScenarioBundleStore store = RollingScenarioBundleStores.newMemoryRollingScenarioBundleStore();
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("code-211", "title-3");
        store.save(item);
        RollingScenarioBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
