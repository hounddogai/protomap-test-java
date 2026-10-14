package com.acme.finance.spendctl.spendlimit.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitCheckpointStore store = SpendLimitCheckpointStores.newMemorySpendLimitCheckpointStore();
        SpendLimitCheckpoint item = SpendLimitCheckpoints.newSpendLimitCheckpoint("code-625", "title-272");
        store.save(item);
        SpendLimitCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
