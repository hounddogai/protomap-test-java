package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateReviewStore store = TemplateReviewStores.newMemoryTemplateReviewStore();
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        store.save(item);
        TemplateReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
