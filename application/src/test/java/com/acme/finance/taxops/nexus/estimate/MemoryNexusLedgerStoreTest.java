package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusLedgerStore store = NexusLedgerStores.newMemoryNexusLedgerStore();
        NexusLedger item = NexusLedgers.newNexusLedger("code-22", "title-690");
        store.save(item);
        NexusLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
