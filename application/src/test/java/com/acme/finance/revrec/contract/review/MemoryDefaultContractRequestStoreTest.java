package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultContractRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultContractRequestStore store = DefaultContractRequestStores.newMemoryDefaultContractRequestStore();
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        store.save(item);
        DefaultContractRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
