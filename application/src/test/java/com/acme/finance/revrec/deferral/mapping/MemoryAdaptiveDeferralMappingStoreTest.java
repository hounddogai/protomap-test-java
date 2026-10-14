package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveDeferralMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveDeferralMappingStore store = AdaptiveDeferralMappingStores.newMemoryAdaptiveDeferralMappingStore();
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        store.save(item);
        AdaptiveDeferralMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
