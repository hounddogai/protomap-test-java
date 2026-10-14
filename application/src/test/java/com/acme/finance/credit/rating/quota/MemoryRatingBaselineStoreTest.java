package com.acme.finance.credit.rating.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingBaselineStore store = RatingBaselineStores.newMemoryRatingBaselineStore();
        RatingBaseline item = RatingBaselines.newRatingBaseline("code-391", "name-226");
        store.save(item);
        RatingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
