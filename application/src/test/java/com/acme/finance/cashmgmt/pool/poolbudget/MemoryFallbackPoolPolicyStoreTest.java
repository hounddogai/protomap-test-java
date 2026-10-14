package com.acme.finance.cashmgmt.pool.poolbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPoolPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPoolPolicyStore store = FallbackPoolPolicyStores.newMemoryFallbackPoolPolicyStore();
        FallbackPoolPolicy item = FallbackPoolPolicies.newFallbackPoolPolicy("code-754", "title-60");
        store.save(item);
        FallbackPoolPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
