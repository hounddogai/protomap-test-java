package com.acme.finance.fpna.scenario.scenariobundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientScenarioBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientScenarioBundleStore store = LenientScenarioBundleStores.newMemoryLenientScenarioBundleStore();
        LenientScenarioBundle item = LenientScenarioBundles.newLenientScenarioBundle("code-877", "name-216");
        store.save(item);
        LenientScenarioBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
