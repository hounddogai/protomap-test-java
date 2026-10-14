package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingGroupStore store = RatingGroupStores.newMemoryRatingGroupStore();
        RatingGroup item = RatingGroups.newRatingGroup("code-29", "title-713");
        store.save(item);
        RatingGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
