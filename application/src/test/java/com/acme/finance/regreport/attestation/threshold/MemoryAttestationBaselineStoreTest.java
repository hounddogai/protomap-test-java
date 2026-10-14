package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationBaselineStore store = AttestationBaselineStores.newMemoryAttestationBaselineStore();
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("code-230", "name-705");
        store.save(item);
        AttestationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
