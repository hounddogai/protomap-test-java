package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantSnapshotStore store = CovenantSnapshotStores.newMemoryCovenantSnapshotStore();
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("code-87", "label-478");
        store.save(item);
        CovenantSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
