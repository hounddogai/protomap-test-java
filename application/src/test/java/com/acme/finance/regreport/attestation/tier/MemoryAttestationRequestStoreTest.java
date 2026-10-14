package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationRequestStore store = AttestationRequestStores.newMemoryAttestationRequestStore();
        AttestationRequest item = AttestationRequests.newAttestationRequest("code-320", "title-861");
        store.save(item);
        AttestationRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
