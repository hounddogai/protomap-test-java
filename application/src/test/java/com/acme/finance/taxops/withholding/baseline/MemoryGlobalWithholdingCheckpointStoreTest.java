package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalWithholdingCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalWithholdingCheckpointStore store = GlobalWithholdingCheckpointStores.newMemoryGlobalWithholdingCheckpointStore();
        GlobalWithholdingCheckpoint item = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint("code-113", "title-897");
        store.save(item);
        GlobalWithholdingCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
