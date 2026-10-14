package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolBaselineStore store = PoolBaselineStores.newMemoryPoolBaselineStore();
        PoolBaseline item = PoolBaselines.newPoolBaseline("code-273", "label-474");
        store.save(item);
        PoolBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
