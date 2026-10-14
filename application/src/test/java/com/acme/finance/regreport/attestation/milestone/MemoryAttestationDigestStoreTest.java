package com.acme.finance.regreport.attestation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationDigestStore store = AttestationDigestStores.newMemoryAttestationDigestStore();
        AttestationDigest item = AttestationDigests.newAttestationDigest("code-861", "title-188");
        store.save(item);
        AttestationDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
