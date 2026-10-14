package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementProfileStore store = RemeasurementProfileStores.newMemoryRemeasurementProfileStore();
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("code-907", "label-995");
        store.save(item);
        RemeasurementProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
