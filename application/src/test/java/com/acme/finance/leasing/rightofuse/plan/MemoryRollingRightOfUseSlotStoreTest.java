package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingRightOfUseSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingRightOfUseSlotStore store = RollingRightOfUseSlotStores.newMemoryRollingRightOfUseSlotStore();
        RollingRightOfUseSlot item = RollingRightOfUseSlots.newRollingRightOfUseSlot("code-221", "label-599");
        store.save(item);
        RollingRightOfUseSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
