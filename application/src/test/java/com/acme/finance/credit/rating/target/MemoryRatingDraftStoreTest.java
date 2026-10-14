package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingDraftStore store = RatingDraftStores.newMemoryRatingDraftStore();
        RatingDraft item = RatingDrafts.newRatingDraft("code-287", "label-143");
        store.save(item);
        RatingDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
