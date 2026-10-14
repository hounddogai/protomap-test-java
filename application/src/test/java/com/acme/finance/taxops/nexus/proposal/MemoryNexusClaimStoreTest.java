package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusClaimStore store = NexusClaimStores.newMemoryNexusClaimStore();
        NexusClaim item = NexusClaims.newNexusClaim("code-944", "label-920");
        store.save(item);
        NexusClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
