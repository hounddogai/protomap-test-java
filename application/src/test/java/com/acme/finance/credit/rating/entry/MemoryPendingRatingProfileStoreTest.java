package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingRatingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingRatingProfileStore store = PendingRatingProfileStores.newMemoryPendingRatingProfileStore();
        PendingRatingProfile item = PendingRatingProfiles.newPendingRatingProfile("code-579", "name-766");
        store.save(item);
        PendingRatingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
