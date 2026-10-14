package com.acme.finance.fpna.variance.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceMilestoneStore store = VarianceMilestoneStores.newMemoryVarianceMilestoneStore();
        VarianceMilestone item = VarianceMilestones.newVarianceMilestone("code-795", "name-931");
        store.save(item);
        VarianceMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
