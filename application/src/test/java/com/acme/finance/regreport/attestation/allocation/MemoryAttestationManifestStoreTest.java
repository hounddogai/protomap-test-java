package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationManifestStore store = AttestationManifestStores.newMemoryAttestationManifestStore();
        AttestationManifest item = AttestationManifests.newAttestationManifest("code-721", "label-798");
        store.save(item);
        AttestationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
