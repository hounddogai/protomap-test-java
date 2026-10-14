package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalNexusDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalNexusDigestStore store = GlobalNexusDigestStores.newMemoryGlobalNexusDigestStore();
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("code-822", "title-890");
        store.save(item);
        GlobalNexusDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
