package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusRecordStore store = NexusRecordStores.newMemoryNexusRecordStore();
        NexusRecord item = NexusRecords.newNexusRecord("code-75", "name-225");
        store.save(item);
        NexusRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
