package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepGroupStore store = SweepGroupStores.newMemorySweepGroupStore();
        SweepGroup item = SweepGroups.newSweepGroup("code-440", "title-269");
        store.save(item);
        SweepGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
