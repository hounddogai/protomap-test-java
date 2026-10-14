package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationBundleStore store = AttestationBundleStores.newMemoryAttestationBundleStore();
        AttestationBundle item = AttestationBundles.newAttestationBundle("code-742", "title-380");
        store.save(item);
        AttestationBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
