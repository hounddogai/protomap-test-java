package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendReviewStore store = VendorSpendReviewStores.newMemoryVendorSpendReviewStore();
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("code-898", "label-673");
        store.save(item);
        VendorSpendReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
