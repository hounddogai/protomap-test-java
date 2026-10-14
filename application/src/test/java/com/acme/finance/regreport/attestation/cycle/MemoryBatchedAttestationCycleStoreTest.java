package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAttestationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAttestationCycleStore store = BatchedAttestationCycleStores.newMemoryBatchedAttestationCycleStore();
        BatchedAttestationCycle item = BatchedAttestationCycles.newBatchedAttestationCycle("code-619", "label-173");
        store.save(item);
        BatchedAttestationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
