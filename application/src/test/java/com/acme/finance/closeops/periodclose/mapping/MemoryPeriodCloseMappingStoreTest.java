package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseMappingStore store = PeriodCloseMappingStores.newMemoryPeriodCloseMappingStore();
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("code-518", "name-406");
        store.save(item);
        PeriodCloseMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
