package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRightOfUseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRightOfUseRollupStore store = ManualRightOfUseRollupStores.newMemoryManualRightOfUseRollupStore();
        ManualRightOfUseRollup item = ManualRightOfUseRollups.newManualRightOfUseRollup("code-18", "name-215");
        store.save(item);
        ManualRightOfUseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
