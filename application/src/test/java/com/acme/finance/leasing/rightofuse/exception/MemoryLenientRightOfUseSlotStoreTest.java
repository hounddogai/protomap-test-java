package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRightOfUseSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRightOfUseSlotStore store = LenientRightOfUseSlotStores.newMemoryLenientRightOfUseSlotStore();
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        store.save(item);
        LenientRightOfUseSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
