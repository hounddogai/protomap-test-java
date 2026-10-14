package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientReceiptVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientReceiptVarianceStore store = LenientReceiptVarianceStores.newMemoryLenientReceiptVarianceStore();
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("code-197", "name-696");
        store.save(item);
        LenientReceiptVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
