package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingExceptionStore store = RatingExceptionStores.newMemoryRatingExceptionStore();
        RatingException item = RatingExceptions.newRatingException("code-366", "name-262");
        store.save(item);
        RatingException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
