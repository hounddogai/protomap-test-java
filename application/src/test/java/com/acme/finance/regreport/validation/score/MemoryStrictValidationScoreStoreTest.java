package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictValidationScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictValidationScoreStore store = StrictValidationScoreStores.newMemoryStrictValidationScoreStore();
        StrictValidationScore item = StrictValidationScores.newStrictValidationScore("code-692", "title-761");
        store.save(item);
        StrictValidationScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
