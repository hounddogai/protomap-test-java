package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationLedgerStore store = AttestationLedgerStores.newMemoryAttestationLedgerStore();
        AttestationLedger item = AttestationLedgers.newAttestationLedger("code-810", "name-160");
        store.save(item);
        AttestationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
