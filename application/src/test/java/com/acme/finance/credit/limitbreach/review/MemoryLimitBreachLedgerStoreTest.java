package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachLedgerStore store = LimitBreachLedgerStores.newMemoryLimitBreachLedgerStore();
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("code-640", "label-563");
        store.save(item);
        LimitBreachLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
