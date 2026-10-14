package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingCashPositionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingCashPositionRequestStore store = PendingCashPositionRequestStores.newMemoryPendingCashPositionRequestStore();
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("code-180", "name-485");
        store.save(item);
        PendingCashPositionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
