package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFilingBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFilingBatchStore store = GlobalFilingBatchStores.newMemoryGlobalFilingBatchStore();
        GlobalFilingBatch item = GlobalFilingBatches.newGlobalFilingBatch("code-574", "name-251");
        store.save(item);
        GlobalFilingBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
