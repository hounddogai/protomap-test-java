package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseCheckpointStore store = RightOfUseCheckpointStores.newMemoryRightOfUseCheckpointStore();
        RightOfUseCheckpoint item = RightOfUseCheckpoints.newRightOfUseCheckpoint("code-209", "label-415");
        store.save(item);
        RightOfUseCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
