package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackProvisionRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackProvisionRecordStore store = FallbackProvisionRecordStores.newMemoryFallbackProvisionRecordStore();
        FallbackProvisionRecord item = FallbackProvisionRecords.newFallbackProvisionRecord("code-884", "label-86");
        store.save(item);
        FallbackProvisionRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
