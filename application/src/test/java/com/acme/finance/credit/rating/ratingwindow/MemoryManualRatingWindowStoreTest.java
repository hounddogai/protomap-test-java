package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRatingWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRatingWindowStore store = ManualRatingWindowStores.newMemoryManualRatingWindowStore();
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("code-477", "label-878");
        store.save(item);
        ManualRatingWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
