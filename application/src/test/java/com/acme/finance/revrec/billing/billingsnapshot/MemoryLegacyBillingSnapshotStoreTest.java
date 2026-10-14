package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyBillingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyBillingSnapshotStore store = LegacyBillingSnapshotStores.newMemoryLegacyBillingSnapshotStore();
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("code-720", "title-433");
        store.save(item);
        LegacyBillingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
