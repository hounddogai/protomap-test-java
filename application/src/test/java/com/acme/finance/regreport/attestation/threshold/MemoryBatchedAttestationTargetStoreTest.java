package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAttestationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAttestationTargetStore store = BatchedAttestationTargetStores.newMemoryBatchedAttestationTargetStore();
        BatchedAttestationTarget item = BatchedAttestationTargets.newBatchedAttestationTarget("code-620", "label-306");
        store.save(item);
        BatchedAttestationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
