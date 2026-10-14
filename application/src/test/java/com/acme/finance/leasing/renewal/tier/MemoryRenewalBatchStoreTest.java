package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalBatchStore store = RenewalBatchStores.newMemoryRenewalBatchStore();
        RenewalBatch item = RenewalBatches.newRenewalBatch("code-68", "name-759");
        store.save(item);
        RenewalBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
