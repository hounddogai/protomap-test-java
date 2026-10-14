package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingLedgerStore store = WithholdingLedgerStores.newMemoryWithholdingLedgerStore();
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("code-774", "name-937");
        store.save(item);
        WithholdingLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
