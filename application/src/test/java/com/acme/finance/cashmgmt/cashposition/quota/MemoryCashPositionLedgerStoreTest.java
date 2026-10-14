package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionLedgerStore store = CashPositionLedgerStores.newMemoryCashPositionLedgerStore();
        CashPositionLedger item = CashPositionLedgers.newCashPositionLedger("code-72", "title-865");
        store.save(item);
        CashPositionLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
