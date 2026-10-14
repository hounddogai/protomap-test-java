package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantLedgerStore store = CovenantLedgerStores.newMemoryCovenantLedgerStore();
        CovenantLedger item = CovenantLedgers.newCovenantLedger("code-198", "name-915");
        store.save(item);
        CovenantLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
