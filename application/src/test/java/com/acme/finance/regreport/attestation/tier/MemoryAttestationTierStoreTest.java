package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationTierStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationTierStore store = AttestationTierStores.newMemoryAttestationTierStore();
        AttestationTier item = AttestationTiers.newAttestationTier("code-434", "title-304");
        store.save(item);
        AttestationTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
