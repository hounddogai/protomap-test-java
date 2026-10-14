package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationOverrideStore store = AttestationOverrideStores.newMemoryAttestationOverrideStore();
        AttestationOverride item = AttestationOverrides.newAttestationOverride("code-138", "label-741");
        store.save(item);
        AttestationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
