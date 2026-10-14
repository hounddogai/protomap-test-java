package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverLedgerStore store = DriverLedgerStores.newMemoryDriverLedgerStore();
        DriverLedger item = DriverLedgers.newDriverLedger("code-706", "label-526");
        store.save(item);
        DriverLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
