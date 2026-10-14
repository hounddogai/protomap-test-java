package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineLedgerStore store = CreditLineLedgerStores.newMemoryCreditLineLedgerStore();
        CreditLineLedger item = CreditLineLedgers.newCreditLineLedger("code-455", "name-955");
        store.save(item);
        CreditLineLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
