package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingRequestStore store = WithholdingRequestStores.newMemoryWithholdingRequestStore();
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("code-354", "name-361");
        store.save(item);
        WithholdingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
