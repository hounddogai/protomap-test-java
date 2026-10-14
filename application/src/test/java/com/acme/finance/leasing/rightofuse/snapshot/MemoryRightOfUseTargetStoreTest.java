package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseTargetStore store = RightOfUseTargetStores.newMemoryRightOfUseTargetStore();
        RightOfUseTarget item = RightOfUseTargets.newRightOfUseTarget("code-314", "name-372");
        store.save(item);
        RightOfUseTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
