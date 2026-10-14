package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionRequestStore store = CashPositionRequestStores.newMemoryCashPositionRequestStore();
        CashPositionRequest item = CashPositionRequests.newCashPositionRequest("code-703", "title-55");
        store.save(item);
        CashPositionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
