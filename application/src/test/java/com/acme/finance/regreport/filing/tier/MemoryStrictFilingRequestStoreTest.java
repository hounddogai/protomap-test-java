package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictFilingRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictFilingRequestStore store = StrictFilingRequestStores.newMemoryStrictFilingRequestStore();
        StrictFilingRequest item = StrictFilingRequests.newStrictFilingRequest("code-935", "title-881");
        store.save(item);
        StrictFilingRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
