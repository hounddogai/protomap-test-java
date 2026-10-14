package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingLedgerStore store = BillingLedgerStores.newMemoryBillingLedgerStore();
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        store.save(item);
        BillingLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
