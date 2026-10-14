package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCreditLineMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCreditLineMappingStore store = AdaptiveCreditLineMappingStores.newMemoryAdaptiveCreditLineMappingStore();
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        store.save(item);
        AdaptiveCreditLineMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
