package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingPolicyBreachSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingPolicyBreachSegmentStore store = RollingPolicyBreachSegmentStores.newMemoryRollingPolicyBreachSegmentStore();
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("code-117", "label-69");
        store.save(item);
        RollingPolicyBreachSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
