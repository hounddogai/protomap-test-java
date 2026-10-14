package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionCheckpointStore store = CashPositionCheckpointStores.newMemoryCashPositionCheckpointStore();
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("code-270", "label-339");
        store.save(item);
        CashPositionCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
