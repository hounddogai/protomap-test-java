package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRatingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRatingWindowStore store = PrimaryRatingWindowStores.newMemoryPrimaryRatingWindowStore();
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        store.save(item);
        PrimaryRatingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
