package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineBatchStore store = CreditLineBatchStores.newMemoryCreditLineBatchStore();
        CreditLineBatch item = CreditLineBatches.newCreditLineBatch("code-955", "title-203");
        store.save(item);
        CreditLineBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
