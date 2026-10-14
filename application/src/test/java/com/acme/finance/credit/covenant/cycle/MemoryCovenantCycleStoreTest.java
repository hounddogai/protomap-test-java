package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantCycleStore store = CovenantCycleStores.newMemoryCovenantCycleStore();
        CovenantCycle item = CovenantCycles.newCovenantCycle("code-740", "label-266");
        store.save(item);
        CovenantCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
