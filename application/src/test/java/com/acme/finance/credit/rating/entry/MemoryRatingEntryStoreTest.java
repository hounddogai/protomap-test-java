package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingEntryStore store = RatingEntryStores.newMemoryRatingEntryStore();
        RatingEntry item = RatingEntries.newRatingEntry("code-254", "title-254");
        store.save(item);
        RatingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
