package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictRatingManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictRatingManifestStore store = StrictRatingManifestStores.newMemoryStrictRatingManifestStore();
        StrictRatingManifest item = StrictRatingManifests.newStrictRatingManifest("code-2", "title-966");
        store.save(item);
        StrictRatingManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
