package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationLedgerStore store = EliminationLedgerStores.newMemoryEliminationLedgerStore();
        EliminationLedger item = EliminationLedgers.newEliminationLedger("code-718", "title-126");
        store.save(item);
        EliminationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
