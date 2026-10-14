package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedRatingOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedRatingOverrideStore store = CappedRatingOverrideStores.newMemoryCappedRatingOverrideStore();
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("code-985", "label-298");
        store.save(item);
        CappedRatingOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
