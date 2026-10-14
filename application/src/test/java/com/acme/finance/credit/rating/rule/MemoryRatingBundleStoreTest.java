package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingBundleStore store = RatingBundleStores.newMemoryRatingBundleStore();
        RatingBundle item = RatingBundles.newRatingBundle("code-75", "name-39");
        store.save(item);
        RatingBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
