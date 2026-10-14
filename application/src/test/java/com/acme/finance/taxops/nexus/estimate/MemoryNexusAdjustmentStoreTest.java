package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusAdjustmentStore store = NexusAdjustmentStores.newMemoryNexusAdjustmentStore();
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("code-824", "label-624");
        store.save(item);
        NexusAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
