package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractReviewStore store = ContractReviewStores.newMemoryContractReviewStore();
        ContractReview item = ContractReviews.newContractReview("code-802", "name-351");
        store.save(item);
        ContractReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
