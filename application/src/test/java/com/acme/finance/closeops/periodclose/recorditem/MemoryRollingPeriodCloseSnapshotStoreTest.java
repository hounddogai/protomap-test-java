package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingPeriodCloseSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingPeriodCloseSnapshotStore store = RollingPeriodCloseSnapshotStores.newMemoryRollingPeriodCloseSnapshotStore();
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        store.save(item);
        RollingPeriodCloseSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
