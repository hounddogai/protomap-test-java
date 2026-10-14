package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationTargetStore store = AttestationTargetStores.newMemoryAttestationTargetStore();
        AttestationTarget item = AttestationTargets.newAttestationTarget("code-212", "title-667");
        store.save(item);
        AttestationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
