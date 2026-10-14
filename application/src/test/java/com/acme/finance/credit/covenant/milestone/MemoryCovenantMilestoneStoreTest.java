package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantMilestoneStore store = CovenantMilestoneStores.newMemoryCovenantMilestoneStore();
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        store.save(item);
        CovenantMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
