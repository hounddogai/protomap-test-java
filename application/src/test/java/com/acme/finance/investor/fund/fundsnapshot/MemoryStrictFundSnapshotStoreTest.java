package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictFundSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictFundSnapshotStore store = StrictFundSnapshotStores.newMemoryStrictFundSnapshotStore();
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("code-86", "title-863");
        store.save(item);
        StrictFundSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
