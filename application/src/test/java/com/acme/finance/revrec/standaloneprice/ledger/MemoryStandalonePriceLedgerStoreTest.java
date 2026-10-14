package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceLedgerStore store = StandalonePriceLedgerStores.newMemoryStandalonePriceLedgerStore();
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        store.save(item);
        StandalonePriceLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
