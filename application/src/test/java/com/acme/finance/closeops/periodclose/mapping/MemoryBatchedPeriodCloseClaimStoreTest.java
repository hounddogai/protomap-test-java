package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPeriodCloseClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPeriodCloseClaimStore store = BatchedPeriodCloseClaimStores.newMemoryBatchedPeriodCloseClaimStore();
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        store.save(item);
        BatchedPeriodCloseClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
