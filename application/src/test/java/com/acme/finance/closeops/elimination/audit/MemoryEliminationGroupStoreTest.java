package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationGroupStore store = EliminationGroupStores.newMemoryEliminationGroupStore();
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        store.save(item);
        EliminationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
