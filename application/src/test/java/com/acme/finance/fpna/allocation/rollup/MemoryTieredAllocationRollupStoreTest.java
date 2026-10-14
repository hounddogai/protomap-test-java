package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAllocationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAllocationRollupStore store = TieredAllocationRollupStores.newMemoryTieredAllocationRollupStore();
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("code-748", "label-405");
        store.save(item);
        TieredAllocationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
