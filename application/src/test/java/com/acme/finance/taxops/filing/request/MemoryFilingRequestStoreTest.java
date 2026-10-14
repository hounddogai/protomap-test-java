package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingRequestStore store = FilingRequestStores.newMemoryFilingRequestStore();
        FilingRequest item = FilingRequests.newFilingRequest("code-428", "title-675");
        store.save(item);
        FilingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
