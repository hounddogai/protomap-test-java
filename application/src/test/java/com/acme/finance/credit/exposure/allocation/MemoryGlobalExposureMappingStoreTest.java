package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalExposureMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalExposureMappingStore store = GlobalExposureMappingStores.newMemoryGlobalExposureMappingStore();
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        store.save(item);
        GlobalExposureMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
