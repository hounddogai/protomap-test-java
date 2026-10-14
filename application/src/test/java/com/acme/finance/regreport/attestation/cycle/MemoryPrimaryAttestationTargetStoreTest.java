package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAttestationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAttestationTargetStore store = PrimaryAttestationTargetStores.newMemoryPrimaryAttestationTargetStore();
        PrimaryAttestationTarget item = PrimaryAttestationTargets.newPrimaryAttestationTarget("code-587", "label-617");
        store.save(item);
        PrimaryAttestationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
