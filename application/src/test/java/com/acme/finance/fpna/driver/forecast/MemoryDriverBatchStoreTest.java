package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverBatchStore store = DriverBatchStores.newMemoryDriverBatchStore();
        DriverBatch item = DriverBatches.newDriverBatch("code-580", "title-645");
        store.save(item);
        DriverBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
