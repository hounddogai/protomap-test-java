package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingPreferenceStore store = RatingPreferenceStores.newMemoryRatingPreferenceStore();
        RatingPreference item = RatingPreferences.newRatingPreference("code-728", "title-337");
        store.save(item);
        RatingPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
