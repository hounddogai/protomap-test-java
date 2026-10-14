package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementDraftStore store = RemeasurementDraftStores.newMemoryRemeasurementDraftStore();
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        store.save(item);
        RemeasurementDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
