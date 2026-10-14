package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledBillingCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledBillingCheckpointStore store = ScheduledBillingCheckpointStores.newMemoryScheduledBillingCheckpointStore();
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("code-251", "label-756");
        store.save(item);
        ScheduledBillingCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
