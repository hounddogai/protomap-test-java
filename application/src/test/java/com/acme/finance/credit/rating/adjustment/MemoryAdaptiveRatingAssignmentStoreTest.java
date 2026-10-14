package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveRatingAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveRatingAssignmentStore store = AdaptiveRatingAssignmentStores.newMemoryAdaptiveRatingAssignmentStore();
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        store.save(item);
        AdaptiveRatingAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
