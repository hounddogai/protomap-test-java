package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionSegmentStore store = ProvisionSegmentStores.newMemoryProvisionSegmentStore();
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        store.save(item);
        ProvisionSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
