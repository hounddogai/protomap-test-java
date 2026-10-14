package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultBillingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultBillingSnapshotStore store = DefaultBillingSnapshotStores.newMemoryDefaultBillingSnapshotStore();
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("code-922", "name-683");
        store.save(item);
        DefaultBillingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
