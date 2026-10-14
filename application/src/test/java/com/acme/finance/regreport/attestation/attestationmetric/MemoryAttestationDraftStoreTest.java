package com.acme.finance.regreport.attestation.attestationmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationDraftStore store = AttestationDraftStores.newMemoryAttestationDraftStore();
        AttestationDraft item = AttestationDrafts.newAttestationDraft("code-563", "name-58");
        store.save(item);
        AttestationDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
