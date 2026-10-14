package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingLedgerStore store = FilingLedgerStores.newMemoryFilingLedgerStore();
        FilingLedger item = FilingLedgers.newFilingLedger("code-705", "title-858");
        store.save(item);
        FilingLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
