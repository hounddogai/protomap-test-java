package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackNexusLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackNexusLedgerStore store = FallbackNexusLedgerStores.newMemoryFallbackNexusLedgerStore();
        FallbackNexusLedger item = FallbackNexusLedgers.newFallbackNexusLedger("code-43", "label-473");
        store.save(item);
        FallbackNexusLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
