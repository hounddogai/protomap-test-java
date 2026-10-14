package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachSegmentStore store = PolicyBreachSegmentStores.newMemoryPolicyBreachSegmentStore();
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("code-632", "label-211");
        store.save(item);
        PolicyBreachSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
