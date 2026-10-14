package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnThresholdStore store = StatutoryReturnThresholdStores.newMemoryStatutoryReturnThresholdStore();
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("code-327", "title-991");
        store.save(item);
        StatutoryReturnThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
