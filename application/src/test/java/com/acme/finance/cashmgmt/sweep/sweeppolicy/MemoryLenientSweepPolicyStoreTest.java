package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientSweepPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientSweepPolicyStore store = LenientSweepPolicyStores.newMemoryLenientSweepPolicyStore();
        LenientSweepPolicy item = LenientSweepPolicies.newLenientSweepPolicy("code-584", "title-156");
        store.save(item);
        LenientSweepPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
