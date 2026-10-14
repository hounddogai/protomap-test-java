package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedNexusDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedNexusDigestStore store = WeightedNexusDigestStores.newMemoryWeightedNexusDigestStore();
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("code-337", "name-182");
        store.save(item);
        WeightedNexusDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
