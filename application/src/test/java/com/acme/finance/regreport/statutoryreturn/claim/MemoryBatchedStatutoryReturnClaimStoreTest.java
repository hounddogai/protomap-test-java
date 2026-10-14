package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedStatutoryReturnClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedStatutoryReturnClaimStore store = BatchedStatutoryReturnClaimStores.newMemoryBatchedStatutoryReturnClaimStore();
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        store.save(item);
        BatchedStatutoryReturnClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
