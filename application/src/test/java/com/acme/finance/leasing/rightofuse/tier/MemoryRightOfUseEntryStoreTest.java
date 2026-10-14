package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseEntryStore store = RightOfUseEntryStores.newMemoryRightOfUseEntryStore();
        RightOfUseEntry item = RightOfUseEntries.newRightOfUseEntry("code-850", "title-452");
        store.save(item);
        RightOfUseEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
