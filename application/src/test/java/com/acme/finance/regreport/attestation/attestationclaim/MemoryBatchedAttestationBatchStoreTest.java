package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAttestationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAttestationBatchStore store = BatchedAttestationBatchStores.newMemoryBatchedAttestationBatchStore();
        BatchedAttestationBatch item = BatchedAttestationBatches.newBatchedAttestationBatch("code-668", "name-830");
        store.save(item);
        BatchedAttestationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
