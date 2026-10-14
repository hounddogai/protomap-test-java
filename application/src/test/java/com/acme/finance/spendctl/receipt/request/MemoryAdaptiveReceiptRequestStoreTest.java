package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveReceiptRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveReceiptRequestStore store = AdaptiveReceiptRequestStores.newMemoryAdaptiveReceiptRequestStore();
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        store.save(item);
        AdaptiveReceiptRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
