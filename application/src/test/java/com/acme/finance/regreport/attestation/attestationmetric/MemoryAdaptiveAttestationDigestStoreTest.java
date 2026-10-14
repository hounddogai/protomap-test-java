package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveAttestationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveAttestationDigestStore store = AdaptiveAttestationDigestStores.newMemoryAdaptiveAttestationDigestStore();
        AdaptiveAttestationDigest item = AdaptiveAttestationDigests.newAdaptiveAttestationDigest("code-434", "title-165");
        store.save(item);
        AdaptiveAttestationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
