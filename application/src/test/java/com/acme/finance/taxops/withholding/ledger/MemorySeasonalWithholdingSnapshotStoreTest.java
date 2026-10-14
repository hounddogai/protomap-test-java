package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalWithholdingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalWithholdingSnapshotStore store = SeasonalWithholdingSnapshotStores.newMemorySeasonalWithholdingSnapshotStore();
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        store.save(item);
        SeasonalWithholdingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
