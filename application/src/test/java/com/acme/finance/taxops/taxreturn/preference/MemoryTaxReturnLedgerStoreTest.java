package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnLedgerStore store = TaxReturnLedgerStores.newMemoryTaxReturnLedgerStore();
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("code-521", "title-697");
        store.save(item);
        TaxReturnLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
