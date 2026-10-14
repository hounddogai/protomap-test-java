package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedAccrualLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedAccrualLedgerStore store = CappedAccrualLedgerStores.newMemoryCappedAccrualLedgerStore();
        CappedAccrualLedger item = CappedAccrualLedgers.newCappedAccrualLedger("code-61", "label-138");
        store.save(item);
        CappedAccrualLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
