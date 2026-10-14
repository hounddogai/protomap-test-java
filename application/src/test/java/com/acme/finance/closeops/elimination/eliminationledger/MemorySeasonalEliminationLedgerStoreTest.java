package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalEliminationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalEliminationLedgerStore store = SeasonalEliminationLedgerStores.newMemorySeasonalEliminationLedgerStore();
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("code-452", "name-994");
        store.save(item);
        SeasonalEliminationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
