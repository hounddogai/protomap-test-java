package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingProfileStore store = RatingProfileStores.newMemoryRatingProfileStore();
        RatingProfile item = RatingProfiles.newRatingProfile("code-433", "title-85");
        store.save(item);
        RatingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
