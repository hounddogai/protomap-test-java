package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceLedgerStore store = VarianceLedgerStores.newMemoryVarianceLedgerStore();
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        store.save(item);
        VarianceLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
