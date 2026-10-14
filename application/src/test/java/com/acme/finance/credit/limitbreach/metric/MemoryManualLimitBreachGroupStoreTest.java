package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLimitBreachGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLimitBreachGroupStore store = ManualLimitBreachGroupStores.newMemoryManualLimitBreachGroupStore();
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("code-70", "title-208");
        store.save(item);
        ManualLimitBreachGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
