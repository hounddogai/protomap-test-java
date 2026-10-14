package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingTemplateStore store = RatingTemplateStores.newMemoryRatingTemplateStore();
        RatingTemplate item = RatingTemplates.newRatingTemplate("code-176", "title-213");
        store.save(item);
        RatingTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
