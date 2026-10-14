package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPeriodCloseMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPeriodCloseMappingStore store = GlobalPeriodCloseMappingStores.newMemoryGlobalPeriodCloseMappingStore();
        GlobalPeriodCloseMapping item = GlobalPeriodCloseMappings.newGlobalPeriodCloseMapping("code-320", "title-175");
        store.save(item);
        GlobalPeriodCloseMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
