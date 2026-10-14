package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolSlotStore store = PoolSlotStores.newMemoryPoolSlotStore();
        PoolSlot item = PoolSlots.newPoolSlot("code-614", "title-691");
        store.save(item);
        PoolSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
