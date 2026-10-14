package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationVarianceStore store = AttestationVarianceStores.newMemoryAttestationVarianceStore();
        AttestationVariance item = AttestationVariances.newAttestationVariance("code-388", "name-224");
        store.save(item);
        AttestationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
