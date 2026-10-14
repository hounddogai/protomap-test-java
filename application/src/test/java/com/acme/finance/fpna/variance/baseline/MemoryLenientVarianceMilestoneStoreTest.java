package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientVarianceMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientVarianceMilestoneStore store = LenientVarianceMilestoneStores.newMemoryLenientVarianceMilestoneStore();
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("code-843", "label-947");
        store.save(item);
        LenientVarianceMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
