package com.acme.finance.regreport.attestation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationPolicyStore store = AttestationPolicyStores.newMemoryAttestationPolicyStore();
        AttestationPolicy item = AttestationPolicies.newAttestationPolicy("code-516", "name-392");
        store.save(item);
        AttestationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
