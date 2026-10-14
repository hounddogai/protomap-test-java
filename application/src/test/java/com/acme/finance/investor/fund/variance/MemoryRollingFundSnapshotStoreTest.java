package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingFundSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingFundSnapshotStore store = RollingFundSnapshotStores.newMemoryRollingFundSnapshotStore();
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("code-292", "name-382");
        store.save(item);
        RollingFundSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
