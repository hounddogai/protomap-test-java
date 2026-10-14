package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRemeasurementDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRemeasurementDigestStore store = FallbackRemeasurementDigestStores.newMemoryFallbackRemeasurementDigestStore();
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("code-462", "label-861");
        store.save(item);
        FallbackRemeasurementDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
