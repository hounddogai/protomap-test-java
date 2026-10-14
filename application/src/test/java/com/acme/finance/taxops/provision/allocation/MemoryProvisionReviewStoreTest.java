package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionReviewStore store = ProvisionReviewStores.newMemoryProvisionReviewStore();
        ProvisionReview item = ProvisionReviews.newProvisionReview("code-984", "title-301");
        store.save(item);
        ProvisionReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
