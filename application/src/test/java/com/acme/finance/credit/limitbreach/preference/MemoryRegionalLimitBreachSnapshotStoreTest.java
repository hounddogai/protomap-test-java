package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalLimitBreachSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalLimitBreachSnapshotStore store = RegionalLimitBreachSnapshotStores.newMemoryRegionalLimitBreachSnapshotStore();
        RegionalLimitBreachSnapshot item = RegionalLimitBreachSnapshots.newRegionalLimitBreachSnapshot("code-413", "label-468");
        store.save(item);
        RegionalLimitBreachSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
