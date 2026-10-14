package com.acme.finance.leasing.rightofuse.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseRollupStore store = RightOfUseRollupStores.newMemoryRightOfUseRollupStore();
        RightOfUseRollup item = RightOfUseRollups.newRightOfUseRollup("code-621", "label-108");
        store.save(item);
        RightOfUseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
