package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationGroupStore store = AttestationGroupStores.newMemoryAttestationGroupStore();
        AttestationGroup item = AttestationGroups.newAttestationGroup("code-480", "name-50");
        store.save(item);
        AttestationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
