package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCapitalCallLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCapitalCallLedgerStore store = LenientCapitalCallLedgerStores.newMemoryLenientCapitalCallLedgerStore();
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("code-864", "name-198");
        store.save(item);
        LenientCapitalCallLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
