package com.acme.finance.closeops.accrual.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualLedgerStore store = AccrualLedgerStores.newMemoryAccrualLedgerStore();
        AccrualLedger item = AccrualLedgers.newAccrualLedger("code-552", "title-730");
        store.save(item);
        AccrualLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
