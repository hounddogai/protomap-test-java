package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedCovenantCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedCovenantCycleStore store = CappedCovenantCycleStores.newMemoryCappedCovenantCycleStore();
        CappedCovenantCycle item = CappedCovenantCycles.newCappedCovenantCycle("code-398", "title-238");
        store.save(item);
        CappedCovenantCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
