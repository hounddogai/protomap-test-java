package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationBatchStore store = AttestationBatchStores.newMemoryAttestationBatchStore();
        AttestationBatch item = AttestationBatches.newAttestationBatch("code-134", "name-627");
        store.save(item);
        AttestationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
