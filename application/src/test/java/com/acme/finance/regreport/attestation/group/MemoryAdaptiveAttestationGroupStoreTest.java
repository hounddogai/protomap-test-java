package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveAttestationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveAttestationGroupStore store = AdaptiveAttestationGroupStores.newMemoryAdaptiveAttestationGroupStore();
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        store.save(item);
        AdaptiveAttestationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
