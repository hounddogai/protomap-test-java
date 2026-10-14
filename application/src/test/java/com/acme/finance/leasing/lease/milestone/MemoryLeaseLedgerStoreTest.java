package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseLedgerStore store = LeaseLedgerStores.newMemoryLeaseLedgerStore();
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        store.save(item);
        LeaseLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
