package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultAttestationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultAttestationClaimStore store = DefaultAttestationClaimStores.newMemoryDefaultAttestationClaimStore();
        DefaultAttestationClaim item = DefaultAttestationClaims.newDefaultAttestationClaim("code-245", "title-137");
        store.save(item);
        DefaultAttestationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
