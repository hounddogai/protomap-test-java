package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyPolicyBreachCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyPolicyBreachCycleStore store = LegacyPolicyBreachCycleStores.newMemoryLegacyPolicyBreachCycleStore();
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("code-777", "title-776");
        store.save(item);
        LegacyPolicyBreachCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
