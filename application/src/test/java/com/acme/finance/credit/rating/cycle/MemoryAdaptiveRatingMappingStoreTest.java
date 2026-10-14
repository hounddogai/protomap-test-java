package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveRatingMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveRatingMappingStore store = AdaptiveRatingMappingStores.newMemoryAdaptiveRatingMappingStore();
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        store.save(item);
        AdaptiveRatingMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
