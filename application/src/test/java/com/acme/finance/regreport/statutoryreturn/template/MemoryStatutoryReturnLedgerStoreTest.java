package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnLedgerStore store = StatutoryReturnLedgerStores.newMemoryStatutoryReturnLedgerStore();
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("code-789", "label-451");
        store.save(item);
        StatutoryReturnLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
