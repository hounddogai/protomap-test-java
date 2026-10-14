package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAllocationBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAllocationBaselineStore store = LegacyAllocationBaselineStores.newMemoryLegacyAllocationBaselineStore();
        LegacyAllocationBaseline item = LegacyAllocationBaselines.newLegacyAllocationBaseline("code-694", "name-6");
        store.save(item);
        LegacyAllocationBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
