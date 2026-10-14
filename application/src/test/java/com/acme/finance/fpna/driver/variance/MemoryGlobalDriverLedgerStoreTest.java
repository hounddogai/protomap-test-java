package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalDriverLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalDriverLedgerStore store = GlobalDriverLedgerStores.newMemoryGlobalDriverLedgerStore();
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("code-358", "title-600");
        store.save(item);
        GlobalDriverLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
