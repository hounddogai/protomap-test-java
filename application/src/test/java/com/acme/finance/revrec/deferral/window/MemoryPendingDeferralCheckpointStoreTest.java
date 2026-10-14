package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDeferralCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDeferralCheckpointStore store = PendingDeferralCheckpointStores.newMemoryPendingDeferralCheckpointStore();
        PendingDeferralCheckpoint item = PendingDeferralCheckpoints.newPendingDeferralCheckpoint("code-464", "name-30");
        store.save(item);
        PendingDeferralCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
