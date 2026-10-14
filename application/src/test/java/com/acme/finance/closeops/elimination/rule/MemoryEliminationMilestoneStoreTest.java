package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationMilestoneStore store = EliminationMilestoneStores.newMemoryEliminationMilestoneStore();
        EliminationMilestone item = EliminationMilestones.newEliminationMilestone("code-743", "name-601");
        store.save(item);
        EliminationMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
