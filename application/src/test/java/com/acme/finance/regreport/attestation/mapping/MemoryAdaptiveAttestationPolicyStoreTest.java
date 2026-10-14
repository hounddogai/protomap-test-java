package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveAttestationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveAttestationPolicyStore store = AdaptiveAttestationPolicyStores.newMemoryAdaptiveAttestationPolicyStore();
        AdaptiveAttestationPolicy item = AdaptiveAttestationPolicies.newAdaptiveAttestationPolicy("code-489", "label-525");
        store.save(item);
        AdaptiveAttestationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
