package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalNexusLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalNexusLedgerStore store = GlobalNexusLedgerStores.newMemoryGlobalNexusLedgerStore();
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("code-312", "title-185");
        store.save(item);
        GlobalNexusLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
