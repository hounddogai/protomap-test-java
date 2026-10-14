package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationRecordStore store = AttestationRecordStores.newMemoryAttestationRecordStore();
        AttestationRecord item = AttestationRecords.newAttestationRecord("code-431", "name-649");
        store.save(item);
        AttestationRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
