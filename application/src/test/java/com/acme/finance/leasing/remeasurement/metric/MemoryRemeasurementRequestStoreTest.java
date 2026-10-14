package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementRequestStore store = RemeasurementRequestStores.newMemoryRemeasurementRequestStore();
        RemeasurementRequest item = RemeasurementRequests.newRemeasurementRequest("code-290", "label-384");
        store.save(item);
        RemeasurementRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
