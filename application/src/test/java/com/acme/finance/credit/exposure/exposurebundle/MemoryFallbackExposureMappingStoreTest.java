package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackExposureMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackExposureMappingStore store = FallbackExposureMappingStores.newMemoryFallbackExposureMappingStore();
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        store.save(item);
        FallbackExposureMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
