package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingPoolRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingPoolRuleStore store = PendingPoolRuleStores.newMemoryPendingPoolRuleStore();
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("code-427", "name-396");
        store.save(item);
        PendingPoolRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
