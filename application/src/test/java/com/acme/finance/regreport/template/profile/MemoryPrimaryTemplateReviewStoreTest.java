package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryTemplateReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryTemplateReviewStore store = PrimaryTemplateReviewStores.newMemoryPrimaryTemplateReviewStore();
        PrimaryTemplateReview item = PrimaryTemplateReviews.newPrimaryTemplateReview("code-169", "label-81");
        store.save(item);
        PrimaryTemplateReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
